package com.example;

/*
String[][] records = {
    {"Alice", "90"},
    {"Bob", "75"},
    {"Bob", "95"},
    {"Charlie", "100"},
    {"Charlie", "100"}
};
*/
import java.util.*;

public class MaxAverageGrade {
    public static double maxAverageGrade(String[][] records) {
        Map<String, double[]> recordMap = new HashMap<>();

        for (String[] record : records) {
            String name = record[0];
            double grade = Double.parseDouble(record[1]);

            recordMap.putIfAbsent(name, new double[] { 0, 0 });

            double[] data = recordMap.get(name);

            data[0] += grade;
            data[1] += 1;
        }

        double maxAvg = 0.0;

        for (double data[] : recordMap.values()) {
            double average = data[0] / data[1];

            maxAvg = Math.max(maxAvg, average);
        }

        return maxAvg;
    }

    public static void main(String[] args) {
        String[][] records = {
                { "Alice", "90" },
                { "Bob", "75" },
                { "Bob", "95" },
                { "Charlie", "100" },
                { "Charlie", "100" }
        };
        System.out.println(maxAverageGrade(records)); // Output: 100.0
    }
}
