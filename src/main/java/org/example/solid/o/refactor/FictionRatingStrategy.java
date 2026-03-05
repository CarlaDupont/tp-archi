package org.example.solid.o.refactor;

public class FictionRatingStrategy implements RatingStrategy {

    @Override
    public double calculate(int reviewCount) {
        return Math.min(5, reviewCount * 0.1 + 2.0);
    }
}