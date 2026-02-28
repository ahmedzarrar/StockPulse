import java.io.IOException;
import java.net.*;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class StockServer {

    private static final int TCP_PORT = 5000;
    private static final int UDP_PORT = 6000;
    private static final String MULTICAST_GROUP = "230.0.0.0";

    public static void main(String[] args) throws IOException {

        ServerSocket tcpServer = new ServerSocket(TCP_PORT);
        System.out.println("Stock Pulse Server Started...");

        // Graceful shutdown
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                tcpServer.close();
                System.out.println("Server shutting down...");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }));

        // Start Stock Engine
        new Thread(new StockEngine()).start();

        // Thread pool for TCP clients
        ExecutorService pool = Executors.newFixedThreadPool(10);

        // TCP SERVER THREAD
        new Thread(() -> {
            try {
                while (true) {
                    Socket clientSocket = tcpServer.accept();
                    pool.execute(new TCPHandler(clientSocket));
                }
            } catch (IOException e) {
                System.out.println("TCP server stopped.");
            }
        }).start();

        // UDP MULTICAST THREAD
        new Thread(() -> {
            try (MulticastSocket udpSocket = new MulticastSocket()) {

                udpSocket.setReuseAddress(true);
                udpSocket.setTimeToLive(1);

                InetAddress group = InetAddress.getByName(MULTICAST_GROUP);

                while (true) {

                    Map<String, Double> prices = StockGenerator.getPrices();

                    String msg = "{\"type\":\"update\",\"data\":" + prices.toString() + "}";

                    byte[] data = msg.getBytes();

                    DatagramPacket packet =
                            new DatagramPacket(data, data.length, group, UDP_PORT);

                    udpSocket.send(packet);

                    System.out.println("Multicast Sent: " + msg);

                    Thread.sleep(2000);
                }

            } catch (Exception e) {
                System.out.println("UDP multicast stopped.");
                e.printStackTrace();
            }
        }).start();
    }
}