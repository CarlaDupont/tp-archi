package org.example.solid.d.refactor;

public class DatabaseDataRepository implements DataRepository {
    @Override
    public void save(String key, String value) {
        System.out.println("Saving to DB: " + key + " = " + value);
    }
}