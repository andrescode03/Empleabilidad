package com.example.projectmanagement.ports.inbound;

import com.example.projectmanagement.domain.User;

public interface RegisterUserUseCase {
    User register(String username, String email, String password);
}
