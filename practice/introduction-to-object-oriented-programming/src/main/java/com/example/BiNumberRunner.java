package com.example;

public class BiNumberRunner {
    public static void main(String[] args) {
        BiNumber numbers = new BiNumber(2, 3);
        System.out.println(numbers.add());
        System.out.println(numbers.multiply());
        numbers.doubleIt();
        System.out.println(numbers.getFirstNumber());
        System.out.println(numbers.getSecondNumber());
    }
}
