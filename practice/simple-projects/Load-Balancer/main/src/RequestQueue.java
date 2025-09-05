import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class RequestQueue {
    private final BlockingQueue<Runnable> requestQueue = new LinkedBlockingQueue<>(1);

    public boolean submitRequest(Runnable request) {
        return requestQueue.offer(request); // returns false if queue full;
    }

    public Runnable takeRequest() throws InterruptedException {
        return requestQueue.take();
    }
}
