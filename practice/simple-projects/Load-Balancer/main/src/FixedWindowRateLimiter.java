import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FixedWindowRateLimiter {
    private final long windowSize;
    private final int requestCountCapacity;
    private final Map<String, Window> requestCountMap = new HashMap<>();

    public FixedWindowRateLimiter(long windowSize, int requestCountCapacity, List<String> servers) {
        this.windowSize = windowSize;
        this.requestCountCapacity = requestCountCapacity;

        for (String server : servers) {
            Window window = new Window(0, System.currentTimeMillis());
            requestCountMap.put(server, window);
        }
    }

    public synchronized boolean allowRequest(String server) {
        long currTime = System.currentTimeMillis();
        Window window = requestCountMap.getOrDefault(server, new Window(0, currTime));
        long startTime = window.getWindowStartTime();

        if (currTime - startTime >= windowSize) {
            window.reset(currTime);
        }
        if (window.getRequestCount() < requestCountCapacity) {
            window.incrementRequestCount();
            return true;
        }
        return false;
    }

    public Map<String, Window> getMap() {
        return requestCountMap;
    }
}
// Window is object with startime and request count
// rate limit -> it gets curr time, we check curr time - start time > window
// size, then we reset
// if curr time - start time < window size, then we increase count
// if count > max req capacity, we hold until window size is reached/reset is
// reached