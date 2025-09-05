public class RequestTask implements Runnable {
    private LoadBalancer loadBalancer;
    private FixedWindowRateLimiter rateLimiter;

    RequestTask(LoadBalancer loadBalancer, FixedWindowRateLimiter rateLimiter) {
        this.loadBalancer = loadBalancer;
        this.rateLimiter = rateLimiter;
    }

    @Override
    public void run() {
        String server = loadBalancer.getNextServer();
        if (!rateLimiter.allowRequest(server)) {
            System.out.println(
                    Thread.currentThread().getName() + " request rejected (rate limit exceeded) on server: " + server);
            return;
        }
        System.out.println(Thread.currentThread().getName() + " sent to: " + server);

    }

}
