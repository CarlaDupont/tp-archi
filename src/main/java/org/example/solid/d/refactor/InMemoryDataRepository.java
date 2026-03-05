package org.example.solid.d.refactor;

import java.util.HashMap;
import java.util.Map;

public class InMemoryDataRepository implements DataRepository {

    private final Map<String, String> store = new HashMap<>();

    @Override
    public void save(String key, String value) {
        store.put(key, value);
        System.out.println("Saving to Memory: " + key + " = " + value);
    }

    public String get(String key) {
        return store.get(key);
    }
}