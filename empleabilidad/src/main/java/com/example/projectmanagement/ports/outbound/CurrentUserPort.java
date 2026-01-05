package com.example.projectmanagement.ports.outbound;

import java.util.UUID;

public interface CurrentUserPort {
    /**
     * Returns the ID of the currently authenticated user.
     * Throws an exception or returns null if no user is authenticated,
     * depending on security requirements.
     */
    UUID getCurrentUserId();
}
