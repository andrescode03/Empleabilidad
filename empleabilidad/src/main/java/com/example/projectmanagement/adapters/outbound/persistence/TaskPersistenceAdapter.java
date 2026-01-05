package com.example.projectmanagement.adapters.outbound.persistence;

import com.example.projectmanagement.adapters.outbound.persistence.entity.TaskEntity;
import com.example.projectmanagement.adapters.outbound.persistence.mapper.TaskMapper;
import com.example.projectmanagement.adapters.outbound.persistence.repository.TaskJpaRepository;
import com.example.projectmanagement.domain.Task;
import com.example.projectmanagement.ports.outbound.TaskRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class TaskPersistenceAdapter implements TaskRepositoryPort {

    private final TaskJpaRepository taskJpaRepository;
    private final TaskMapper taskMapper;

    @Override
    public Task save(Task task) {
        TaskEntity entity = taskMapper.toEntity(task);
        TaskEntity saved = taskJpaRepository.save(entity);
        return taskMapper.toDomain(saved);
    }

    @Override
    public Optional<Task> findById(UUID id) {
        return taskJpaRepository.findById(id)
                .map(taskMapper::toDomain);
    }

    @Override
    public List<Task> findAllByProjectId(UUID projectId) {
        return taskJpaRepository.findAllByProjectId(projectId)
                .stream()
                .map(taskMapper::toDomain)
                .collect(Collectors.toList());
    }
}
