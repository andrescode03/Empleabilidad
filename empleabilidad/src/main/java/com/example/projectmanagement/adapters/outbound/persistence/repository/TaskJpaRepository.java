package com.example.projectmanagement.adapters.outbound.persistence.repository;

import com.example.projectmanagement.adapters.outbound.persistence.entity.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TaskJpaRepository extends JpaRepository<TaskEntity, UUID> {
    List<TaskEntity> findAllByProjectId(UUID projectId);
}
