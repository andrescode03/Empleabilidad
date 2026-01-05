package com.example.projectmanagement.domain;

import java.util.UUID;

public class Task {
    private final UUID id;
    private final UUID projectId;
    private final String title;
    private final boolean completed;
    private final boolean deleted;

    public Task(UUID id, UUID projectId, String title, boolean completed, boolean deleted) {
        this.id = id;
        this.projectId = projectId;
        this.title = title;
        this.completed = completed;
        this.deleted = deleted;
    }

    public UUID getId() {
        return id;
    }

    public UUID getProjectId() {
        return projectId;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public Task complete() {
        if (this.completed) {
            throw new com.example.projectmanagement.domain.exception.BusinessRuleViolationException(
                    "Task is already completed.");
        }
        return new Task(this.id, this.projectId, this.title, true, this.deleted);
    }
}
