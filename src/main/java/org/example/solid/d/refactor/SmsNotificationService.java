package org.example.solid.d.refactor;

public class SmsNotificationService implements NotificationService {
    @Override
    public void notify(String userId, String message) {
        System.out.println("SMS to " + userId + ": " + message);
    }
}