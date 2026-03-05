package org.example.tparchi;

import org.example.tparchi.service.NotificationService;
import org.example.tparchi.service.factory.EmailNotificationFactory;
import org.example.tparchi.service.factory.NotificationFactory;
import org.example.tparchi.service.simplefactory.NotificationServiceFactory;
import org.example.tparchi.service.simplefactory.NotificationType;

public class FactoryDemo {

    public static void main(String[] args) {
        NotificationFactory emailFactory = new EmailNotificationFactory();
        NotificationService email = emailFactory.create();
        email.send("carla@mail.com", "Bonjour depuis Multiple Factory Classes");

        NotificationService sms = NotificationServiceFactory.create(NotificationType.SMS);
        sms.send("0600000000", "Bonjour depuis Simple Factory");
    }
}