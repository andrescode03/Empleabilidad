package com.example.projectmanagement.ports.inbound;

import java.util.UUID;

public interface CompleteTaskUseCase {
    void completeTask(UUID taskId);
}
