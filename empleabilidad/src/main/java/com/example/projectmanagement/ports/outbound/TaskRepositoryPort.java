package com.example.projectmanagement.ports.outbound;

import com.example.projectmanagement.domain.Task;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TaskRepositoryPort {
    Task save(Task task);

    Optional<Task> findById(UUID id);

    List<Task> findAllByProjectId(UUID projectId);
    // soft delete handling is usually done in save() by setting deleted=true, or
    // specific delete method
}
