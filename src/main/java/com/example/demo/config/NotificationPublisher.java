package com.example.demo.config;

import com.example.demo.entity.NotificationEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationPublisher {

    private final ApplicationEventPublisher eventPublisher;

    // Publish event normally
    public void sendNotification(String message, String userId) {
        eventPublisher.publishEvent(new NotificationEvent(this, message, userId));
    }

    public void sendNotificationWithRetry(String message, String userId) {
        int attempts = 0;

        while (attempts < 3) {
            try {
                sendNotification(message, userId);
                return;
            } catch (Exception e) {
                attempts++;
                log.error("Retry attempt {} failed: {}", attempts, e.getMessage());
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException ignored) {}
            }
        }

        log.error("Failed to send notification after 3 attempts.");
    }

    @Component
    public static class NotificationListener {

        @EventListener
        public void handleNotification(NotificationEvent event) {
            System.out.println(
                    "Notification sent to user " + event.userId() +
                            ": " + event.message()
            );
        }
    }
}
