class Server {
    private String id;
    private double cpuUsage; // in percentage
    private double memoryUsage; // in percentage
    private double diskUsage; // in percentage

    public Server(String id) {
        this.id = id;
    }

    public void updateUsage(double cpu, double memory, double disk) {
        this.cpuUsage = cpu;
        this.memoryUsage = memory;
        this.diskUsage = disk;
    }

    public String getId() {
        return id;
    }

    public double getCpuUsage() {
        return cpuUsage;
    }

    public double getMemoryUsage() {
        return memoryUsage;
    }

    public double getDiskUsage() {
        return diskUsage;
    }
}
