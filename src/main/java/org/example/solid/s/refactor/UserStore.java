package org.example.solid.s.refactor;

import java.util.ArrayList;
import java.util.List;

public class UserStore {
    private final List<String> users = new ArrayList<>();

    public void add(String username) {
        users.add(username);
    }

    public void remove(String username) {
        users.remove(username);
    }

    public boolean exists(String username) {
        return users.contains(username);
    }
}