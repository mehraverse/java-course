public class Window {
    private int requestCount;
    private long windowStartTime;

    public Window(int requestCount, long windowStartTime) {
        this.requestCount = requestCount;
        this.windowStartTime = windowStartTime;
    }

    public int getRequestCount() {
        return requestCount;
    }

    public long getWindowStartTime() {
        return windowStartTime;
    }

    public void incrementRequestCount() {
        requestCount++;
    }

    public void reset(long newStartTime) {
        windowStartTime = newStartTime;
        requestCount = 0;
    }
}
