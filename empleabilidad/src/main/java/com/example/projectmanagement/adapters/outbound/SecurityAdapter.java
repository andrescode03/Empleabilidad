package com.example.projectmanagement.adapters.outbound;

import com.example.projectmanagement.infrastructure.security.SecurityUserDetails;
import com.example.projectmanagement.ports.outbound.CurrentUserPort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class SecurityAdapter implements CurrentUserPort {

    @Override
    public UUID getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated() ||
                !(authentication.getPrincipal() instanceof SecurityUserDetails)) {
            // Depending on requirements, return null or throw exception.
            // Since our use cases generally require a user, throwing might be better
            // or let the service handle null.
            // For now, return null to be safe if called in non-secured context.
            return null;
        }

        SecurityUserDetails userDetails = (SecurityUserDetails) authentication.getPrincipal();
        return userDetails.getId();
    }
}
