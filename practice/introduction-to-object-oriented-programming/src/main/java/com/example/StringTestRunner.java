package com.example;

import java.util.Scanner;

public class StringTestRunner {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String str;
            do {
                System.out.print("Enter the string: ");
                str = scanner.nextLine();
            } while (!str.contains("hello"));
        }
    }
}
