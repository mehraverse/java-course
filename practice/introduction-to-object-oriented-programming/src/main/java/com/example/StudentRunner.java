package com.example;

import java.math.BigDecimal;

public class StudentRunner {
    public static void main(String[] args) {
        Student student = new Student("Sam", 82, 78, 77, 90, 67, 78, 90);
        // int number = student.getNumberOfmarks();
        int sum = student.getTotalSumOfMarks();
        int maximumMark = student.getMaximumMark();
        BigDecimal average = student.getAverageMarks();
        System.out.println("sum: " + sum + ", max: " + maximumMark + ", average: " + average);
        System.out.println(student);

        student.addNewMark(80);
        student.removeMarkAtIndex(2);
        System.out.println(student);
    }
}
