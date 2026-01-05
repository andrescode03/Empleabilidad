package com.example.projectmanagement.adapters.inbound.rest.dto;

import com.example.projectmanagement.domain.Project;
import org.springframework.stereotype.Component;

@Component
public class DtoMapper {

    public ProjectResponse toProjectResponse(Project project) {
        return new ProjectResponse(
                project.getId(),
                project.getOwnerId(),
                project.getName(),
                project.getStatus().name());
    }

    public com.example.projectmanagement.adapters.inbound.rest.dto.TaskResponse toTaskResponse(
            com.example.projectmanagement.domain.Task task) {
        return new com.example.projectmanagement.adapters.inbound.rest.dto.TaskResponse(
                task.getId(),
                task.getProjectId(),
                task.getTitle(),
                task.isCompleted());
    }
}
