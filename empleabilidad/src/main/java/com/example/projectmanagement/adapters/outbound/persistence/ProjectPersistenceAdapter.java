package com.example.projectmanagement.adapters.outbound.persistence;

import com.example.projectmanagement.adapters.outbound.persistence.entity.ProjectEntity;
import com.example.projectmanagement.adapters.outbound.persistence.mapper.ProjectMapper;
import com.example.projectmanagement.adapters.outbound.persistence.repository.ProjectJpaRepository;
import com.example.projectmanagement.domain.Project;
import com.example.projectmanagement.ports.outbound.ProjectRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ProjectPersistenceAdapter implements ProjectRepositoryPort {

    private final ProjectJpaRepository projectJpaRepository;
    private final ProjectMapper projectMapper;

    @Override
    public Project save(Project project) {
        ProjectEntity entity = projectMapper.toEntity(project);
        ProjectEntity saved = projectJpaRepository.save(entity);
        return projectMapper.toDomain(saved);
    }

    @Override
    public Optional<Project> findById(UUID id) {
        return projectJpaRepository.findById(id)
                .map(projectMapper::toDomain);
    }

    @Override
    public List<Project> findAllByOwnerId(UUID ownerId) {
        return projectJpaRepository.findAllByOwnerId(ownerId)
                .stream()
                .map(projectMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Project project) {
        projectJpaRepository.deleteById(project.getId());
    }
}
