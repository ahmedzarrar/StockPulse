import java.net.*;

public class UDPClient {

    private static final int PORT = 6000;
    private static final String GROUP = "230.0.0.0";

    public static void main(String[] args) {

        try (MulticastSocket socket = new MulticastSocket(PORT)) {

            InetAddress group = InetAddress.getByName(GROUP);
            socket.joinGroup(group);

            System.out.println("Joined multicast group...");

            byte[] buffer = new byte[1024];

            while (true) {

                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

                socket.receive(packet);

                String msg = new String(packet.getData(), 0, packet.getLength());

                System.out.println("[Stock Update] " + msg);
            }

        } catch (Exception e) {
            System.out.println("UDP Client stopped.");
            e.printStackTrace();
        }
    }
}