package org.example.solid.d.refactor;

public class EmailNotificationService implements NotificationService {
    @Override
    public void notify(String userId, String message) {
        System.out.println("Email to " + userId + ": " + message);
    }
}