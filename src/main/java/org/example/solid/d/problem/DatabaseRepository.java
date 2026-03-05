package org.example.solid.d.problem;

public class DatabaseRepository {
    public void save(String key, String value) {
        System.out.println("Saving to DB: " + key + " = " + value);
    }
}