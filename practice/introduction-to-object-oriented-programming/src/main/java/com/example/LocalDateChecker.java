package com.example;

import java.time.LocalDateTime;

public class LocalDateChecker {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();
        System.out.println(now.getNano());
    }
}
