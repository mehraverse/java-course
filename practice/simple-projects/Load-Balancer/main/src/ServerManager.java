import java.util.Random;

public class ServerManager implements Runnable {
    LoadBalancer lb;

    ServerManager(LoadBalancer lb) {
        this.lb = lb;
    }

    public void run() {
        Random rand = new Random();
        while (!Thread.currentThread().isInterrupted()) {
            String newServer = "Server" + (rand.nextInt(3) + 4);
            synchronized (lb) {
                System.out.println("Adding new server: " + newServer);
                lb.addServer(newServer, true, 2);
            }
            try {
                Thread.sleep(15000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
            synchronized (lb) {
                int remover = rand.nextInt(9);
                System.out.println("Remove server: Server" + remover);
                lb.removeServer("Server" + remover);
            }
        }
    }

}
