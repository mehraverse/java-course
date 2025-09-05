public class Main {
    public static void main(String[] args) {
        Server server1 = new Server("server-1");
        Server server2 = new Server("server-2");

        server1.updateUsage(88.5, 70.0, 60.0);
        server2.updateUsage(50.0, 92.0, 85.0);
        MonitoringAgent monitoringAgent = new MonitoringAgent(server1);
        monitoringAgent.collectAndUpdate();

        Monitor monitor = new Monitor();
        monitor.addServer(server1);
        monitor.addServer(server2);

        monitor.checkUsage();
    }
}