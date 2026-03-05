package org.example.tparchi.model;

import java.util.List;

public class BookTest {

    public static void main(String[] args) {

        Book book1 = Book.builder()
                .title("Clean Code")
                .author("Robert C. Martin")
                .isbn("123456789")
                .addTag("Programming")
                .addTag("Software")
                .build();

        Book book2 = Book.builder()
                .title("Design Patterns")
                .publisher("Addison-Wesley")
                .tags(List.of("Architecture", "OOP"))
                .build();

        System.out.println(book1);
        System.out.println(book2);
    }
}