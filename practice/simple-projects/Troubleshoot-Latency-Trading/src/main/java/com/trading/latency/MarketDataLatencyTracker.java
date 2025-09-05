package com.trading.latency;

import java.time.LocalDateTime;
import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class MarketDataLatencyTracker {
    private static final Logger logger = Logger.getLogger("LatencyLogger");

    static {
        try {
            FileHandler fh = new FileHandler("latency.log", true);
            fh.setFormatter(new SimpleFormatter());
            logger.addHandler(fh);
            logger.setUseParentHandlers(false);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void packetReceived() {
        logTimestamp("Packet Received");
    }

    public void decoded() {
        logTimestamp("Decoded");
    }

    public void processed() {
        logTimestamp("Processed");
    }

    public void delivered() {
        logTimestamp("Delivered");
    }

    private void logTimestamp(String stage) {
        LocalDateTime timestamp = LocalDateTime.now();
        logger.info(stage + " at " + timestamp);
    }

}
