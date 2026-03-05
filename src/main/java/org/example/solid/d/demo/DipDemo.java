package org.example.solid.d.demo;

import org.example.solid.d.refactor.*;

public class DipDemo {

    public static void main(String[] args) {
        OrderService s1 = new OrderService(
                new EmailNotificationService(),
                new DatabaseDataRepository()
        );
        s1.createOrder("user1", "bookA");

        OrderService s2 = new OrderService(
                new SmsNotificationService(),
                new InMemoryDataRepository()
        );
        s2.createOrder("user2", "bookB");
    }
}