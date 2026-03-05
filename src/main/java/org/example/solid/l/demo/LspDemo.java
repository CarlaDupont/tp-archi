package org.example.solid.l.demo;

import org.example.solid.l.refactor.*;

import java.util.List;

public class LspDemo {

    public static void main(String[] args) {

        List<Bird> birds = List.of(
                new Sparrow(),
                new Ostrich()
        );

        for (Bird bird : birds) {
            bird.eat();
        }

        List<Flyer> flyers = List.of(
                new Sparrow()
        );

        for (Flyer flyer : flyers) {
            flyer.fly();
        }
    }
}