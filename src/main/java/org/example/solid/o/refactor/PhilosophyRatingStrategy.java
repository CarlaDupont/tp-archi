package org.example.solid.o.refactor;

public class PhilosophyRatingStrategy implements RatingStrategy {

    @Override
    public double calculate(int reviewCount) {
        return Math.min(5, reviewCount * 0.12 + 2.8);
    }
}