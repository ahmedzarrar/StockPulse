import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Map;

public class TCPHandler implements Runnable {

    private final Socket socket;

    public TCPHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (PrintWriter out = new PrintWriter(socket.getOutputStream(), true)){
            System.out.println("New TCP client connected: " + socket.getInetAddress());
            while (true) {
                Map<String, Double> prices = StockGenerator.getPrices();
                double tslaPrice = prices.get("TSLA");
                if (tslaPrice < 690) {
                    out.println("ALERT: TSLA dropped below $690! Current: $" + tslaPrice);
                }
                Thread.sleep(5000);
            }
        } catch (Exception e) {
            System.out.println("Client disconnected: " + socket.getInetAddress());
        } finally {
            try {
                socket.close();
            } catch (IOException ignored) {}
        }
    }
}