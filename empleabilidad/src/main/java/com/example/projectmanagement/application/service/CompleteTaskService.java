package com.example.projectmanagement.application.service;

import com.example.projectmanagement.domain.Project;
import com.example.projectmanagement.domain.Task;
import com.example.projectmanagement.domain.exception.ForbiddenOperationException;
import com.example.projectmanagement.domain.exception.ResourceNotFoundException;
import com.example.projectmanagement.ports.inbound.CompleteTaskUseCase;
import com.example.projectmanagement.ports.outbound.AuditLogPort;
import com.example.projectmanagement.ports.outbound.CurrentUserPort;
import com.example.projectmanagement.ports.outbound.NotificationPort;
import com.example.projectmanagement.ports.outbound.ProjectRepositoryPort;
import com.example.projectmanagement.ports.outbound.TaskRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CompleteTaskService implements CompleteTaskUseCase {

    private final TaskRepositoryPort taskRepositoryPort;
    private final ProjectRepositoryPort projectRepositoryPort;
    private final CurrentUserPort currentUserPort;
    private final AuditLogPort auditLogPort;
    private final NotificationPort notificationPort;

    @Override
    @Transactional
    public void completeTask(UUID taskId) {
        UUID currentUserId = currentUserPort.getCurrentUserId();

        Task task = taskRepositoryPort.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + taskId));

        Project project = projectRepositoryPort.findById(task.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found for task: " + taskId));

        if (!project.getOwnerId().equals(currentUserId)) {
            throw new ForbiddenOperationException("Only the owner can complete tasks.");
        }

        Task completedTask = task.complete();
        taskRepositoryPort.save(completedTask);

        auditLogPort.register("COMPLETE_TASK", taskId);
        notificationPort.notify("Task completed: " + task.getTitle());
    }
}
