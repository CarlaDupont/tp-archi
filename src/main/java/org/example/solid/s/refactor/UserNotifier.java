package org.example.solid.s.refactor;

public class UserNotifier {
    public void notify(String username, String message) {
        System.out.println("Email sent to " + username + ": " + message);
    }
}