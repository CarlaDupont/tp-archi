package org.example.tparchi.service;

public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String to, String message) {
        System.out.println("SMS to " + to + " : " + message);
    }
}