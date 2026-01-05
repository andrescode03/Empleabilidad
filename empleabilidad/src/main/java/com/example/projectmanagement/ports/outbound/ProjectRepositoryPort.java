package com.example.projectmanagement.ports.outbound;

import com.example.projectmanagement.domain.Project;
import java.util.Optional;
import java.util.UUID;
import java.util.List;

public interface ProjectRepositoryPort {
    Project save(Project project);

    Optional<Project> findById(UUID id);

    List<Project> findAllByOwnerId(UUID ownerId);

    void delete(Project project); // soft delete implementation in adapter
}
