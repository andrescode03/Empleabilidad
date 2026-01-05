package com.example.projectmanagement.ports.inbound;

import com.example.projectmanagement.domain.Project;

public interface CreateProjectUseCase {
    Project createProject(String name);
}
