package com.example.projectmanagement.domain;

import java.util.UUID;

public class Project {
    private final UUID id;
    private final UUID ownerId;
    private final String name;
    private final ProjectStatus status;
    private final boolean deleted;

    public Project(UUID id, UUID ownerId, String name, ProjectStatus status, boolean deleted) {
        this.id = id;
        this.ownerId = ownerId;
        this.name = name;
        this.status = status;
        this.deleted = deleted;
    }

    public UUID getId() {
        return id;
    }

    public UUID getOwnerId() {
        return ownerId;
    }

    public String getName() {
        return name;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public Project activate() {
        if (this.status == ProjectStatus.ACTIVE) {
            return this; // Or throw exception if redundant
        }
        return new Project(this.id, this.ownerId, this.name, ProjectStatus.ACTIVE, this.deleted);
    }
}
