package org.example.tparchi.service.factory;

import org.example.tparchi.service.EmailNotificationService;
import org.example.tparchi.service.NotificationService;

public class EmailNotificationFactory implements NotificationFactory {
    @Override
    public NotificationService create() {
        return new EmailNotificationService();
    }
}