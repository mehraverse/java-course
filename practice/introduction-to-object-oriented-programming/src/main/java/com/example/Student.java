package com.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;

public class Student {
    private String name;
    private ArrayList<Integer> markList = new ArrayList<>();

    public Student(String name, int... markList) {
        this.name = name;
        for (int mark : markList) {
            this.markList.add(Integer.valueOf(mark));
        }
    }

    public int getTotalSumOfMarks() {
        int sum = 0;
        for (int mark : markList) {
            sum += mark;
        }
        return sum;
    }

    public int getMaximumMark() {
        return Collections.max(markList);
    }

    public BigDecimal getAverageMarks() {
        BigDecimal sum = BigDecimal.valueOf(getTotalSumOfMarks());
        BigDecimal numberOfMarks = BigDecimal.valueOf(markList.size());
        return sum.divide(numberOfMarks, 3, RoundingMode.UP);
    }

    public String toString() {
        return name + markList;
    }

    public void addNewMark(int newMark) {
        markList.add(newMark);
    }

    public void removeMarkAtIndex(int index) {
        markList.remove(index);
    }
}
