package com.example.projectmanagement.adapters.outbound.persistence.mapper;

import com.example.projectmanagement.adapters.outbound.persistence.entity.ProjectEntity;
import com.example.projectmanagement.domain.Project;
import org.springframework.stereotype.Component;

@Component
public class ProjectMapper {

    public ProjectEntity toEntity(Project domain) {
        if (domain == null)
            return null;
        return new ProjectEntity(
                domain.getId(),
                domain.getOwnerId(),
                domain.getName(),
                domain.getStatus(),
                domain.isDeleted());
    }

    public Project toDomain(ProjectEntity entity) {
        if (entity == null)
            return null;
        return new Project(
                entity.getId(),
                entity.getOwnerId(),
                entity.getName(),
                entity.getStatus(),
                entity.isDeleted());
    }
}
