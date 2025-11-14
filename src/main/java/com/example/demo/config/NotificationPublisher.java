package com.example.demo.config;

import org.springframework.stereotype.Service;

@Service
public class NotificationPublisher {

    public void sendNotification(String message) {
        System.out.println(" Notification sent: " + message);
    }
}
