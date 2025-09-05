package com.in28minutes.real_world_example;

import org.springframework.stereotype.Component;

@Component
public class MySQLDataService implements DataService {
    public int[] retrieveData() {
        return new int[] { 11, 22, 33, 44, 55 };
    }
}
