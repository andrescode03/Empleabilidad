package com.example.projectmanagement.adapters.outbound;

import com.example.projectmanagement.ports.outbound.NotificationPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class NotificationAdapter implements NotificationPort {

    @Override
    public void notify(String message) {
        log.info("NOTIFICATION -> {}", message);
    }
}
