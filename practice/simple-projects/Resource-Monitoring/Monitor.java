import java.util.ArrayList;
import java.util.List;

class Monitor {
    private List<Server> servers = new ArrayList<>();
    private double cpuThreshold = 85.0;
    private double memoryThreshold = 90.0;
    private double diskThreshold = 80.0;

    public void addServer(Server server) {
        servers.add(server);
    }

    public void checkUsage() {
        List<Alert> alerts = new ArrayList<>();
        for (Server s : servers) {
            if (s.getCpuUsage() > cpuThreshold) {
                alerts.add(new Alert(s.getId(), "CPU", s.getCpuUsage()));
            }
            if (s.getMemoryUsage() > memoryThreshold) {
                alerts.add(new Alert(s.getId(), "Memory", s.getMemoryUsage()));
            }
            if (s.getDiskUsage() > diskThreshold) {
                alerts.add(new Alert(s.getId(), "Disk", s.getDiskUsage()));
            }
        }
        alerts.forEach(System.out::println);
    }
}
