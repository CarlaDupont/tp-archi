package org.example.solid.o.refactor;

import java.util.HashMap;
import java.util.Map;

public class BookRater {

    private final Map<String, RatingStrategy> strategies = new HashMap<>();

    public BookRater() {
        strategies.put("fiction", new FictionRatingStrategy());
        strategies.put("science", new ScienceRatingStrategy());
        strategies.put("history", new HistoryRatingStrategy());
    }

    public double calculateRating(String bookType, int reviewCount) {
        RatingStrategy strategy = strategies.get(bookType);
        if (strategy == null) return 0;
        return strategy.calculate(reviewCount);
    }

    public void addStrategy(String bookType, RatingStrategy strategy) {
        strategies.put(bookType, strategy);
    }
}