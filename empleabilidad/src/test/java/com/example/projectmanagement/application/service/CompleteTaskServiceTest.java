package com.example.projectmanagement.application.service;

import com.example.projectmanagement.domain.Project;
import com.example.projectmanagement.domain.ProjectStatus;
import com.example.projectmanagement.domain.Task;
import com.example.projectmanagement.domain.exception.BusinessRuleViolationException;
import com.example.projectmanagement.domain.exception.ForbiddenOperationException;
import com.example.projectmanagement.ports.outbound.AuditLogPort;
import com.example.projectmanagement.ports.outbound.CurrentUserPort;
import com.example.projectmanagement.ports.outbound.NotificationPort;
import com.example.projectmanagement.ports.outbound.ProjectRepositoryPort;
import com.example.projectmanagement.ports.outbound.TaskRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CompleteTaskServiceTest {

    @Mock
    private TaskRepositoryPort taskRepositoryPort;
    @Mock
    private ProjectRepositoryPort projectRepositoryPort;
    @Mock
    private CurrentUserPort currentUserPort;
    @Mock
    private AuditLogPort auditLogPort;
    @Mock
    private NotificationPort notificationPort;

    @InjectMocks
    private CompleteTaskService completeTaskService;

    private UUID taskId;
    private UUID projectId;
    private UUID ownerId;
    private Task activeTask;
    private Project project;

    @BeforeEach
    void setUp() {
        taskId = UUID.randomUUID();
        projectId = UUID.randomUUID();
        ownerId = UUID.randomUUID();
        activeTask = new Task(taskId, projectId, "Test Task", false, false);
        project = new Project(projectId, ownerId, "Test Project", ProjectStatus.ACTIVE, false);
    }

    @Test
    void shouldCompleteTask_AndGenerateAuditAndNotification_WhenValid() {
        // Arrange
        when(currentUserPort.getCurrentUserId()).thenReturn(ownerId);
        when(taskRepositoryPort.findById(taskId)).thenReturn(Optional.of(activeTask));
        when(projectRepositoryPort.findById(projectId)).thenReturn(Optional.of(project));

        // Act
        completeTaskService.completeTask(taskId);

        // Assert
        verify(taskRepositoryPort).save(argThat(Task::isCompleted));
        verify(auditLogPort).register("COMPLETE_TASK", taskId);
        verify(notificationPort).notify(anyString());
    }

    @Test
    void shouldFailToComplete_WhenAlreadyCompleted() {
        // Arrange
        Task completedTask = new Task(taskId, projectId, "Test Task", true, false);
        when(currentUserPort.getCurrentUserId()).thenReturn(ownerId);
        when(taskRepositoryPort.findById(taskId)).thenReturn(Optional.of(completedTask));
        when(projectRepositoryPort.findById(projectId)).thenReturn(Optional.of(project));

        // Act & Assert
        assertThrows(BusinessRuleViolationException.class, () -> completeTaskService.completeTask(taskId));
        verify(taskRepositoryPort, never()).save(any());
    }

    @Test
    void shouldFailToComplete_WhenNotOwner() {
        // Arrange
        UUID otherUserId = UUID.randomUUID();
        when(currentUserPort.getCurrentUserId()).thenReturn(otherUserId);
        when(taskRepositoryPort.findById(taskId)).thenReturn(Optional.of(activeTask));
        when(projectRepositoryPort.findById(projectId)).thenReturn(Optional.of(project));

        // Act & Assert
        assertThrows(ForbiddenOperationException.class, () -> completeTaskService.completeTask(taskId));
        verify(taskRepositoryPort, never()).save(any());
    }
}
