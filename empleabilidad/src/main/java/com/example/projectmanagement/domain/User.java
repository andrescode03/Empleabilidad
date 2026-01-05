package com.example.projectmanagement.domain;

import java.util.UUID;

public class User {
    private final UUID id;
    private final String username;
    private final String email;
    private final String password; // hashed

    public User(UUID id, String username, String email, String password) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public UUID getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
}
