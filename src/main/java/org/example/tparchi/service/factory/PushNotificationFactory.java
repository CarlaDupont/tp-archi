package org.example.tparchi.service.factory;

import org.example.tparchi.service.NotificationService;
import org.example.tparchi.service.PushNotificationService;

public class PushNotificationFactory implements NotificationFactory {
    @Override
    public NotificationService create() {
        return new PushNotificationService();
    }
}