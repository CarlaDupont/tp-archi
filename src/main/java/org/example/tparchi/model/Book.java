package org.example.tparchi.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Book {

    private final String title;
    private final String author;
    private final String publisher;
    private final String isbn;
    private final List<String> tags;

    private Book(Builder builder) {
        this.title = builder.title;
        this.author = builder.author;
        this.publisher = builder.publisher;
        this.isbn = builder.isbn;
        this.tags = Collections.unmodifiableList(new ArrayList<>(builder.tags));
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getPublisher() { return publisher; }
    public String getIsbn() { return isbn; }
    public List<String> getTags() { return tags; }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publisher='" + publisher + '\'' +
                ", isbn='" + isbn + '\'' +
                ", tags=" + tags +
                '}';
    }

    public static class Builder {
        private String title;
        private String author;
        private String publisher;
        private String isbn;
        private List<String> tags = new ArrayList<>();

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder author(String author) {
            this.author = author;
            return this;
        }

        public Builder publisher(String publisher) {
            this.publisher = publisher;
            return this;
        }

        public Builder isbn(String isbn) {
            this.isbn = isbn;
            return this;
        }

        public Builder tags(List<String> tags) {
            if (tags == null) {
                this.tags = new ArrayList<>();
            } else {
                this.tags = new ArrayList<>(tags);
            }
            return this;
        }

        public Builder addTag(String tag) {
            if (tag != null && !tag.isBlank()) {
                this.tags.add(tag);
            }
            return this;
        }

        public Book build() {
            if (title == null || title.isBlank()) {
                throw new IllegalStateException("Title is required");
            }
            return new Book(this);
        }
    }
}