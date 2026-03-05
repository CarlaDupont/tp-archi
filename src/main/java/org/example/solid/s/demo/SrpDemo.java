package org.example.solid.s.demo;

import org.example.solid.s.refactor.*;

public class SrpDemo {

    public static void main(String[] args) {
        UserRegistrationService service = new UserRegistrationService(
                new UserValidator(),
                new UserStore(),
                new UserRepository(),
                new UserNotifier()
        );

        service.register("carla", "carla@mail.com");
    }
}