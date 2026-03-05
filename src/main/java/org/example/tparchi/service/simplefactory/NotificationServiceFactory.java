package org.example.tparchi.service.simplefactory;

import org.example.tparchi.service.EmailNotificationService;
import org.example.tparchi.service.NotificationService;
import org.example.tparchi.service.PushNotificationService;
import org.example.tparchi.service.SmsNotificationService;

public class NotificationServiceFactory {

    public static NotificationService create(NotificationType type) {
        if (type == null) throw new IllegalArgumentException("type is required");

        return switch (type) {
            case EMAIL -> new EmailNotificationService();
            case SMS -> new SmsNotificationService();
            case PUSH -> new PushNotificationService();
        };
    }
}