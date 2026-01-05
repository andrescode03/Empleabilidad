package com.example.projectmanagement.ports.inbound;

import java.util.UUID;

public interface ActivateProjectUseCase {
    void activateProject(UUID projectId);
}
