package com.example;

import java.util.ArrayList;
import java.util.List;

public class Book {
    private String name;
    private int id;
    private String author;
    private List<BookReview> reviews = new ArrayList<>();

    public Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
    }

    public void addReview(BookReview review) {
        this.reviews.add(review);
    }

    @Override
    public String toString() {
        return String.format("Book: %s, Author: %s, ID: %d%nReviews: %s",
                name, author, id, reviews);
    }
}
