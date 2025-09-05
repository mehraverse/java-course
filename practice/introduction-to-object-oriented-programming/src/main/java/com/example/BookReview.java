package com.example;

public class BookReview {
    private int id;
    private String description;
    private int rating;

    public BookReview(int id, String description, int rating) {
        this.id = id;
        this.description = description;
        this.rating = rating;
    }

    public String getDescription() {
        return description;
    }

    public int getRating() {
        return rating;
    }

    public int getId() {
        return id;
    }

    public String toString() {
        return String.format("Review: %s, Rating: %d", description, rating);
    }
}
