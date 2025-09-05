package com.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class HighFive {
    public static void main(String[] args) {
        int[][] items = {
                { 1, 91 }, { 1, 92 }, { 2, 93 }, { 2, 97 }, { 1, 60 },
                { 2, 77 }, { 1, 65 }, { 1, 87 }, { 1, 100 }, { 2, 100 }, { 2, 76 },
                { 2, 100 }, { 2, 100 }
        };

        Map<Integer, PriorityQueue<Integer>> map = new HashMap<>();

        for (int[] item : items) {
            int id = item[0];
            int score = item[1];

            map.putIfAbsent(id, new PriorityQueue<>());
            PriorityQueue<Integer> scoreList = map.get(id);
            scoreList.add(score);
            if (scoreList.size() > 5) {
                scoreList.poll();
            }
        }

        List<int[]> result = new ArrayList<>();
        for (Map.Entry<Integer, PriorityQueue<Integer>> entry : map.entrySet()) {
            int sum = 0;
            for (int value : entry.getValue()) {
                sum += value;
            }
            int id = entry.getKey();
            int average = sum / 5;
            result.add(new int[] { id, average });
        }

        for (int[] pair : result) {
            System.out.println("ID: " + pair[0] + ", Average: " + pair[1]);
        }
    }
}