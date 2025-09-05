package com.trading.latency;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

public class LatencyLogReader {
    Map<String, LocalDateTime> stageTimestamps = new LinkedHashMap<>();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    public void readLogFile(String filepath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filepath))) {// br reads from disk stores buffer in
                                                                                // memory, through which readLine()
                                                                                // retrieves from
            String line;
            while ((line = br.readLine()) != null) {
                if (line.contains("Packet Received") || line.contains("Decoded") || line.contains("Processed")
                        || line.contains("Delivered")) {

                    String[] parts = line.split("at ");
                    if (parts.length == 2) {
                        String stage = parts[0].split(": ")[1].trim(); // get stage
                        String timeStr = parts[1].trim().substring(0, 19);
                        LocalDateTime timestamp = LocalDateTime.parse(timeStr, formatter);
                        // System.out.println("Stage: " + stage + " at timestamp: " + timestamp);
                        stageTimestamps.put(stage, timestamp);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        printLatencies(stageTimestamps);
    }

    private void printLatencies(Map<String, LocalDateTime> stages) {
        LocalDateTime prev = null;
        for (Map.Entry<String, LocalDateTime> entry : stages.entrySet()) {
            String stage = entry.getKey();
            LocalDateTime time = entry.getValue();
            if (prev != null) {
                long diff = java.time.Duration.between(prev, time).toMillis();
                System.out.println(stage + " latency: " + diff + " ms");
            }
            prev = time;
        }
    }

    public static void main(String[] args) {
        LatencyLogReader reader = new LatencyLogReader();
        reader.readLogFile("latency.log");
    }
}
