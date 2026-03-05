package org.example.solid.o.demo;

import org.example.solid.o.refactor.*;

public class OcpDemo {

    public static void main(String[] args) {

        BookRater rater = new BookRater();

        System.out.println("Fiction: " + rater.calculateRating("fiction", 10));

        rater.addStrategy("philosophy", new PhilosophyRatingStrategy());

        System.out.println("Philosophy: " + rater.calculateRating("philosophy", 10));
    }
}