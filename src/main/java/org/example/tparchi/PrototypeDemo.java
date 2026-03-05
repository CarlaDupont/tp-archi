package org.example.tparchi;

import org.example.tparchi.model.UserPreferences;

import java.util.List;

public class PrototypeDemo {

    public static void main(String[] args) {

        UserPreferences original = new UserPreferences(
                "Dark",
                true,
                List.of("Science", "Programming")
        );

        UserPreferences clone = original.clone();

        clone.setTheme("Light");
        clone.addCategory("History");

        System.out.println("Original: " + original);
        System.out.println("Clone: " + clone);
    }
}