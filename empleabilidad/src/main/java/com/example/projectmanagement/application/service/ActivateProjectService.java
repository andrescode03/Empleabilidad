package com.example.projectmanagement.application.service;

import com.example.projectmanagement.domain.Project;
import com.example.projectmanagement.domain.Task;
import com.example.projectmanagement.domain.exception.BusinessRuleViolationException;
import com.example.projectmanagement.domain.exception.ForbiddenOperationException;
import com.example.projectmanagement.domain.exception.ResourceNotFoundException;
import com.example.projectmanagement.ports.inbound.ActivateProjectUseCase;
import com.example.projectmanagement.ports.outbound.AuditLogPort;
import com.example.projectmanagement.ports.outbound.CurrentUserPort;
import com.example.projectmanagement.ports.outbound.NotificationPort;
import com.example.projectmanagement.ports.outbound.ProjectRepositoryPort;
import com.example.projectmanagement.ports.outbound.TaskRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ActivateProjectService implements ActivateProjectUseCase {

    private final ProjectRepositoryPort projectRepositoryPort;
    private final TaskRepositoryPort taskRepositoryPort;
    private final CurrentUserPort currentUserPort;
    private final AuditLogPort auditLogPort;
    private final NotificationPort notificationPort;

    @Override
    @Transactional
    public void activateProject(UUID projectId) {
        UUID currentUserId = currentUserPort.getCurrentUserId();

        Project project = projectRepositoryPort.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found: " + projectId));

        if (!project.getOwnerId().equals(currentUserId)) {
            throw new ForbiddenOperationException("Only the owner can activate the project.");
        }

        List<Task> tasks = taskRepositoryPort.findAllByProjectId(projectId);

        // Rule: Project can only be activated if it has at least one active task.
        // Assuming "active task" means not deleted and not completed.
        boolean hasActiveTasks = tasks.stream()
                .anyMatch(t -> !t.isDeleted() && !t.isCompleted());

        if (!hasActiveTasks) {
            throw new BusinessRuleViolationException("Project cannot be activated without at least one active task.");
        }

        Project activatedProject = project.activate();
        projectRepositoryPort.save(activatedProject);

        auditLogPort.register("ACTIVATE_PROJECT", projectId);
        notificationPort.notify("Project activated: " + activatedProject.getName());
    }
}
