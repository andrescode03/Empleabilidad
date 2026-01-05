package com.example.projectmanagement.adapters.outbound.persistence.repository;

import com.example.projectmanagement.adapters.outbound.persistence.entity.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProjectJpaRepository extends JpaRepository<ProjectEntity, UUID> {
    List<ProjectEntity> findAllByOwnerId(UUID ownerId);
}
