package com.example;

import java.util.*;

public class FindMangoSeller {
    private Deque<String> dq;
    private HashSet<String> set;

    public FindMangoSeller() {
        dq = new ArrayDeque<>();
        set = new HashSet<>();
    }

    void execute(Map<String, List<String>> map) {
        List<String> neighBours = map.get("Alice");
        for (String neighbour : neighBours) {
            dq.offerFirst(neighbour);
        }
        set.add("Alice");
        while (!dq.isEmpty()) {
            String checkingElement = dq.pollLast();
            if (checkingElement.equals("Eve")) {
                System.out.println("Found mango seller: Eve!");
                return;
            } else {
                // skip checking if already checked
                if (set.contains(checkingElement)) {
                    continue;// if element exists in set, continue to next element
                } else {// else add new neighbours to the map, if they exist
                    List<String> nextNeighbours = map.get(checkingElement);
                    if (nextNeighbours != null) {
                        for (String n : nextNeighbours) {
                            dq.offerFirst(n);
                        }
                    }
                    set.add(checkingElement);
                }
            }
            System.out.println("Checking element: " + checkingElement);
            System.out.println("Set contains: " + set.toString());
        }
        System.out.println("Mango seller not found");
        return;
    }
}
