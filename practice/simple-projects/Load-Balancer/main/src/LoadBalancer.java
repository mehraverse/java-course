import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LoadBalancer {
    private final List<String> servers;
    private final Map<String, Integer> serverWeights;
    private final Map<String, Integer> currentWeights = new HashMap<>();
    private final Map<String, Boolean> healthStatus;
    private int totalWeight = 0;
    private FixedWindowRateLimiter rl;

    public LoadBalancer(List<String> servers, Map<String, Integer> serverWeights, Map<String, Boolean> healthStatus,
            FixedWindowRateLimiter rl) {
        if (servers == null || servers.isEmpty())
            throw new IllegalArgumentException("Server list cannot be empty");
        this.servers = servers;
        this.serverWeights = serverWeights;
        this.healthStatus = healthStatus;
        this.rl = rl;

        for (String server : servers) {
            int weight = serverWeights.getOrDefault(server, 1);
            totalWeight += weight;
            currentWeights.put(server, 0);
        }
    }

    public synchronized String getNextServer() {
        String selected = null;
        int maxCurrentWeight = Integer.MIN_VALUE;

        for (String server : servers) {
            if (!healthStatus.get(server)) {
                continue;
            }

            int cw = currentWeights.get(server) + serverWeights.get(server);
            currentWeights.put(server, cw);

            if (cw > maxCurrentWeight) {
                maxCurrentWeight = cw;
                selected = server;
            }
        }

        if (selected == null)
            return null; // no healthy server found

        currentWeights.put(selected, currentWeights.get(selected) - totalWeight);

        return selected;
    }

    public synchronized void setServerHealth(String server, boolean status) {
        healthStatus.put(server, status);
    }

    public synchronized void addServer(String server, boolean health, int weight) {
        servers.add(server);
        healthStatus.put(server, health);
        serverWeights.put(server, weight);
        totalWeight += weight;
        currentWeights.put(server, 0);
    }

    public synchronized boolean removeServer(String server) {
        if (servers.contains(server)) {
            healthStatus.remove(server);
            totalWeight -= serverWeights.getOrDefault(server, 0);
            serverWeights.remove(server);
            currentWeights.remove(server);
            rl.getMap().remove(server);// remove server from rate limiting map
            return servers.remove(server);
        }
        System.out.println(server + " does not exist");
        return false;
    }

    public synchronized void updateWeight(String server, int newWeight) {
        if (!servers.contains(server)) {
            System.out.println("Server does not exist, weight not updated: " + server);
            return;
        }
        int originalWeight = serverWeights.get(server);
        int difference = newWeight - originalWeight;

        totalWeight = totalWeight + difference;
        currentWeights.put(server, currentWeights.getOrDefault(server, 0) + difference);

        serverWeights.put(server, newWeight);
        return;
    }
}
