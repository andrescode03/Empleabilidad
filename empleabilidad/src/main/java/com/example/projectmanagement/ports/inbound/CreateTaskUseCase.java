package com.example.projectmanagement.ports.inbound;

import com.example.projectmanagement.domain.Task;
import java.util.UUID;

public interface CreateTaskUseCase {
    Task createTask(UUID projectId, String title);
}
