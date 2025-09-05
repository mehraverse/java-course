import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LoadBalancerTest {
    public static void main(String[] args) throws InterruptedException {
        List<String> servers = new ArrayList<>(Arrays.asList("Server1", "Server2", "Server3"));
        Map<String, Boolean> healthStatus = new HashMap<>();
        healthStatus.put("Server1", false);
        healthStatus.put("Server2", true);
        healthStatus.put("Server3", true);

        Map<String, Integer> serverWeights = new HashMap<>();
        serverWeights.put("Server1", 1);
        serverWeights.put("Server2", 5);
        serverWeights.put("Server3", 3);

        FixedWindowRateLimiter rl = new FixedWindowRateLimiter(60000, 5, servers);
        LoadBalancer lb = new LoadBalancer(servers, serverWeights, healthStatus, rl);
        RequestQueue requestQueue = new RequestQueue();

        // ExecutorService with fixed thread pool for consumers
        ExecutorService consumerPool = Executors.newFixedThreadPool(3);

        // Producer threads submit tasks for 10 seconds
        Thread producer1 = new Thread(() -> {
            long start = System.currentTimeMillis();
            while (System.currentTimeMillis() - start < 100000) {
                // System.out.println(Thread.currentThread().getName() + " sent getNewServer
                // request to queue");
                requestQueue.submitRequest(new RequestTask(lb, rl));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            System.out.println("Producer1 Stopped Producing Tasks");
        }, "Producer-1");

        Thread producer2 = new Thread(() -> {
            long start = System.currentTimeMillis();
            while (System.currentTimeMillis() - start < 100000) {
                // System.out.println(Thread.currentThread().getName() + " sent getNewServer
                // request to queue");
                requestQueue.submitRequest(new RequestTask(lb, rl));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            System.out.println("Producer2 Stopped Producing Tasks");
        }, "Producer-2");

        producer1.start();
        producer2.start();

        // Start consumer threads using ExecutorService (Activating all 3 threads)
        for (int i = 0; i < 3; i++) {
            consumerPool.submit(() -> {
                while (!Thread.currentThread().isInterrupted()) {
                    try {
                        Runnable task = requestQueue.takeRequest();
                        task.run();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            });
        }

        // Health-monitor
        Thread t3 = new Thread(() -> {
            String server = "Server1";
            Random rand = new Random();
            while (!Thread.currentThread().isInterrupted()) {
                boolean status = rand.nextBoolean();
                System.out.println(server + " health status: " + (status ? "UP" : "DOWN"));
                synchronized (lb) {
                    lb.setServerHealth(server, status);
                }
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }, "Health-monitor");

        // Server Manager
        Thread t4 = new Thread(new ServerManager(lb));

        t3.setDaemon(true);
        t3.start();
        // so that server manager can exit once non-daemon threads (the main
        // thread/consumerpool)
        // exits or shutsdown
        t4.setDaemon(true);
        t4.start();

        /*
         * try {
         * Thread.sleep(20000);
         * } catch (InterruptedException e) {
         * e.printStackTrace();
         * }
         * System.out.println("Main thread interrupting Health-monitor");
         * t3.interrupt();
         */
        producer1.join();
        producer2.join();
        System.out.println("Intiating shutdown of consumerPool");
        consumerPool.shutdown();
    }
}
