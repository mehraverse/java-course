package com.example;

import java.util.*;

public class FriendNetworkGraph {
    public static void main(String[] args) {
        // Define the friend network using an array format
        Map<String, List<String>> friendNetwork = new HashMap<>();

        friendNetwork.put("Alice", Arrays.asList("Bob", "Claire", "David"));
        friendNetwork.put("Bob", Arrays.asList("Random", "Claire", "Hey"));
        friendNetwork.put("Claire", Arrays.asList("Noone", "Someone", "Else"));
        friendNetwork.put("David", Arrays.asList("Ram", "Sham", "Eve"));
        friendNetwork.put("Eve", Arrays.asList("Bob", "David"));

        // Print the friend network
        for (Map.Entry<String, List<String>> entry : friendNetwork.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        FindMangoSeller find = new FindMangoSeller();
        find.execute(friendNetwork);
    }
}