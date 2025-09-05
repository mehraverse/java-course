package com.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class IntervalOrder {
    public static List<int[]> sortIntervals(int[][] intervals) {
        Map<Integer, int[]> map = new HashMap<>();
        Set<Integer> endPoints = new HashSet<>();

        for (int[] interval : intervals) {
            map.put(interval[0], interval);
            endPoints.add(interval[1]);
        }

        int start = -1;
        for (int[] interval : intervals) {
            if (!endPoints.contains(interval[0])) {
                start = interval[0];
                break;
            }
        }

        List<int[]> result = new ArrayList<>();
        while (map.containsKey(start)) {
            int[] interval = map.get(start);
            result.add(interval);
            start = interval[1];
        }

        return result;
    }

    public static void main(String[] args) {
        int[][] intervals = { { 5, 10 }, { 10, 20 }, { 1, 5 }, { 20, 25 } };
        List<int[]> sortedIntervals = sortIntervals(intervals);

        for (int[] interval : sortedIntervals) {
            System.out.println(Arrays.toString(interval));
        }
    }
}
