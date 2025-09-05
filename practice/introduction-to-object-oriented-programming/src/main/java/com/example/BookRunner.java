package com.example;

public class BookRunner {
    public static void main(String[] args) {
        Book book = new Book(123, "Object Oriented Programming", "Ranga");

        book.addReview(new BookReview(10, "Great Book", 5));
        book.addReview(new BookReview(101, "Awesome", 5));

        System.out.println(book);
    }
}
