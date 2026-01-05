package com.example.projectmanagement.adapters.inbound.rest;

import com.example.projectmanagement.adapters.inbound.rest.dto.CreateTaskRequest;
import com.example.projectmanagement.adapters.inbound.rest.dto.DtoMapper;
import com.example.projectmanagement.adapters.inbound.rest.dto.TaskResponse;
import com.example.projectmanagement.domain.Task;
import com.example.projectmanagement.ports.inbound.CompleteTaskUseCase;
import com.example.projectmanagement.ports.inbound.CreateTaskUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TaskController {

    private final CreateTaskUseCase createTaskUseCase;
    private final CompleteTaskUseCase completeTaskUseCase;
    private final com.example.projectmanagement.ports.outbound.TaskRepositoryPort taskRepositoryPort;
    private final DtoMapper dtoMapper;

    @PostMapping("/projects/{projectId}/tasks")
    public ResponseEntity<TaskResponse> createTask(
            @PathVariable UUID projectId,
            @RequestBody CreateTaskRequest request) {
        Task task = createTaskUseCase.createTask(projectId, request.getTitle());
        return ResponseEntity.ok(dtoMapper.toTaskResponse(task));
    }

    @GetMapping("/projects/{projectId}/tasks")
    public ResponseEntity<java.util.List<TaskResponse>> listTasks(@PathVariable UUID projectId) {
        java.util.List<Task> tasks = taskRepositoryPort.findAllByProjectId(projectId);
        java.util.List<TaskResponse> response = tasks.stream()
                .map(dtoMapper::toTaskResponse)
                .collect(java.util.stream.Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/tasks/{id}/complete")
    public ResponseEntity<Void> completeTask(@PathVariable UUID id) {
        completeTaskUseCase.completeTask(id);
        return ResponseEntity.noContent().build();
    }
}
