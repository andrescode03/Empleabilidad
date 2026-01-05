package com.example.projectmanagement.ports.outbound;

import java.util.UUID;

public interface AuditLogPort {
    void register(String action, UUID entityId);
}
