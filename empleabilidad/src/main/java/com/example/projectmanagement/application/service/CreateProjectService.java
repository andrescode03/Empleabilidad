package com.example.projectmanagement.application.service;

import com.example.projectmanagement.domain.Project;
import com.example.projectmanagement.domain.ProjectStatus;
import com.example.projectmanagement.ports.inbound.CreateProjectUseCase;
import com.example.projectmanagement.ports.outbound.CurrentUserPort;
import com.example.projectmanagement.ports.outbound.ProjectRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CreateProjectService implements CreateProjectUseCase {

    private final ProjectRepositoryPort projectRepositoryPort;
    private final CurrentUserPort currentUserPort;

    @Override
    @Transactional
    public Project createProject(String name) {
        UUID ownerId = currentUserPort.getCurrentUserId();
        Project project = new Project(
                UUID.randomUUID(),
                ownerId,
                name,
                ProjectStatus.DRAFT,
                false);
        return projectRepositoryPort.save(project);
    }
}
