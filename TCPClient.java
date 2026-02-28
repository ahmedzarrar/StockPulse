import java.io.*;
import java.net.*;

public class TCPClient {
    public static void main(String[] args) {
        try (
            Socket socket = new Socket("192.168.0.127", 5000); // server IP and port
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))
        ) {
            System.out.println("Connected to Stock Pulse TCP alert server...");
            String alert;
            while ((alert = in.readLine()) != null) {
                System.out.println(alert);
            }
        } catch (IOException e) {
            System.err.println("Disconnected from TCP server.");

        }
    }
}
