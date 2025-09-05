public class Alert {
    private String serverId;
    private String metric;
    private double value;

    public Alert(String serverId, String metric, double value) {
        this.serverId = serverId;
        this.metric = metric;
        this.value = value;
    }

    @Override
    public String toString() {
        return "ALERT: " + metric + " usage high on " + serverId + " (" + value + "%)";
    }
}
