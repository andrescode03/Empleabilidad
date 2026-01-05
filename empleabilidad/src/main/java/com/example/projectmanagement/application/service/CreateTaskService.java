package com.example.projectmanagement.application.service;

import com.example.projectmanagement.domain.Project;
import com.example.projectmanagement.domain.Task;
import com.example.projectmanagement.domain.exception.ForbiddenOperationException;
import com.example.projectmanagement.domain.exception.ResourceNotFoundException;
import com.example.projectmanagement.ports.inbound.CreateTaskUseCase;
import com.example.projectmanagement.ports.outbound.CurrentUserPort;
import com.example.projectmanagement.ports.outbound.ProjectRepositoryPort;
import com.example.projectmanagement.ports.outbound.TaskRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CreateTaskService implements CreateTaskUseCase {

    private final TaskRepositoryPort taskRepositoryPort;
    private final ProjectRepositoryPort projectRepositoryPort;
    private final CurrentUserPort currentUserPort;

    @Override
    @Transactional
    public Task createTask(UUID projectId, String title) {
        UUID currentUserId = currentUserPort.getCurrentUserId();

        Project project = projectRepositoryPort.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found: " + projectId));

        if (!project.getOwnerId().equals(currentUserId)) {
            throw new ForbiddenOperationException("You can only add tasks to your own projects.");
        }

        Task task = new Task(
                UUID.randomUUID(),
                projectId,
                title,
                false,
                false);

        return taskRepositoryPort.save(task);
    }
}
