package org.example.tparchi;

import org.example.tparchi.config.DatabaseConfig;
import org.example.tparchi.config.LibraryConfig;

public class SingletonDemo {

    public static void main(String[] args) {
        DatabaseConfig c1 = DatabaseConfig.getInstance();
        DatabaseConfig c2 = DatabaseConfig.getInstance();

        System.out.println("DatabaseConfig same instance: " + (c1 == c2));

        LibraryConfig l1 = LibraryConfig.INSTANCE;
        LibraryConfig l2 = LibraryConfig.INSTANCE;

        System.out.println("LibraryConfig same instance: " + (l1 == l2));
    }
}