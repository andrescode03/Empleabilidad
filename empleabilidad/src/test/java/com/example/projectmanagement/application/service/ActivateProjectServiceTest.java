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

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ActivateProjectServiceTest {

    @Mock
    private ProjectRepositoryPort projectRepositoryPort;
    @Mock
    private TaskRepositoryPort taskRepositoryPort;
    @Mock
    private CurrentUserPort currentUserPort;
    @Mock
    private AuditLogPort auditLogPort;
    @Mock
    private NotificationPort notificationPort;

    @InjectMocks
    private ActivateProjectService activateProjectService;

    private UUID projectId;
    private UUID ownerId;
    private Project draftProject;

    @BeforeEach
    void setUp() {
        projectId = UUID.randomUUID();
        ownerId = UUID.randomUUID();
        draftProject = new Project(projectId, ownerId, "Test Project", ProjectStatus.DRAFT, false);
    }

    @Test
    void shouldActivateProject_WhenHasActiveTasksAndIsOwner() {
        // Arrange
        when(currentUserPort.getCurrentUserId()).thenReturn(ownerId);
        when(projectRepositoryPort.findById(projectId)).thenReturn(Optional.of(draftProject));

        Task activeTask = new Task(UUID.randomUUID(), projectId, "Task 1", false, false);
        when(taskRepositoryPort.findAllByProjectId(projectId)).thenReturn(List.of(activeTask));

        // Act
        activateProjectService.activateProject(projectId);

        // Assert
        verify(projectRepositoryPort).save(argThat(p -> p.getStatus() == ProjectStatus.ACTIVE));
        verify(auditLogPort).register("ACTIVATE_PROJECT", projectId);
        verify(notificationPort).notify(anyString());
    }

    @Test
    void shouldFailToActivate_WhenNoActiveTasks() {
        // Arrange
        when(currentUserPort.getCurrentUserId()).thenReturn(ownerId);
        when(projectRepositoryPort.findById(projectId)).thenReturn(Optional.of(draftProject));
        when(taskRepositoryPort.findAllByProjectId(projectId)).thenReturn(Collections.emptyList());

        // Act & Assert
        assertThrows(BusinessRuleViolationException.class, () -> activateProjectService.activateProject(projectId));
        verify(projectRepositoryPort, never()).save(any());
    }

    @Test
    void shouldFailToActivate_WhenNotOwner() {
        // Arrange
        UUID otherUserId = UUID.randomUUID();
        when(currentUserPort.getCurrentUserId()).thenReturn(otherUserId);
        when(projectRepositoryPort.findById(projectId)).thenReturn(Optional.of(draftProject));

        // Act & Assert
        assertThrows(ForbiddenOperationException.class, () -> activateProjectService.activateProject(projectId));
        verify(projectRepositoryPort, never()).save(any());
    }
}
