package com.trading.latency;

public class MockMarketDataFeed {
    private final MarketDataLatencyTracker tracker = new MarketDataLatencyTracker();

    public void simulateDataFlow() throws InterruptedException {
        tracker.packetReceived();
        Thread.sleep(5000); // simulate network delay

        tracker.decoded();
        Thread.sleep(3000); // simulate decoding delay

        tracker.processed();
        Thread.sleep(4000); // simulate processing delay

        tracker.delivered();
    }

    public static void main(String[] args) throws InterruptedException {
        MockMarketDataFeed feed = new MockMarketDataFeed();
        feed.simulateDataFlow();
    }
}
