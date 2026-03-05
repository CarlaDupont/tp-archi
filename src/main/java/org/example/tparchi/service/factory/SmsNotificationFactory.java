package org.example.tparchi.service.factory;

import org.example.tparchi.service.NotificationService;
import org.example.tparchi.service.SmsNotificationService;

public class SmsNotificationFactory implements NotificationFactory {
    @Override
    public NotificationService create() {
        return new SmsNotificationService();
    }
}