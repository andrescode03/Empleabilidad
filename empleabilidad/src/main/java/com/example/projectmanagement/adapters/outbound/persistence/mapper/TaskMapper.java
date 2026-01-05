package com.example.projectmanagement.adapters.outbound.persistence.mapper;

import com.example.projectmanagement.adapters.outbound.persistence.entity.TaskEntity;
import com.example.projectmanagement.domain.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public TaskEntity toEntity(Task domain) {
        if (domain == null)
            return null;
        return new TaskEntity(
                domain.getId(),
                domain.getProjectId(),
                domain.getTitle(),
                domain.isCompleted(),
                domain.isDeleted());
    }

    public Task toDomain(TaskEntity entity) {
        if (entity == null)
            return null;
        return new Task(
                entity.getId(),
                entity.getProjectId(),
                entity.getTitle(),
                entity.isCompleted(),
                entity.isDeleted());
    }
}
