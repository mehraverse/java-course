import com.sun.management.OperatingSystemMXBean;

import java.io.File;
import java.lang.management.ManagementFactory;

public class MonitoringAgent {
    private Server server;
    private OperatingSystemMXBean osBean;

    public MonitoringAgent(Server server) {
        this.server = server;
        this.osBean = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
    }

    public void collectAndUpdate() {
        double cpuLoad = osBean.getCpuLoad() * 100;
        double totalMemory = osBean.getTotalMemorySize();
        double freeMemory = osBean.getFreeMemorySize();
        double memoryUsage = ((totalMemory - freeMemory) / totalMemory) * 100;

        File root = new File("/");
        long totalDisk = root.getTotalSpace();
        long freeDisk = root.getFreeSpace();
        double diskUsage = ((double) (totalDisk - freeDisk) / totalDisk) * 100;

        server.updateUsage(cpuLoad, memoryUsage, diskUsage);
    }
}
