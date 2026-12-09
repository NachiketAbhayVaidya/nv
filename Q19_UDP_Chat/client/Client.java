import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Client {
    static final int PORT = 3319;

    private static final int PEER_PORT = 3319;

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PEER_PORT + 1)) {
            Thread sender = new Thread(() -> {
                Scanner sc = new Scanner(System.in);
                try {
                    while (sc.hasNextLine()) {
                        String message = sc.nextLine();
                        byte[] bytes = message.getBytes(StandardCharsets.UTF_8);
                        if (bytes.length > 4096) {
                            System.out.println("Message too long");
                            continue;
                        }
                        socket.send(new DatagramPacket(bytes, bytes.length, InetAddress.getLoopbackAddress(), PEER_PORT));
                        if (message.equalsIgnoreCase("exit")) break;
                    }
                } catch (IOException e) {
                    System.out.println("Chat closed");
                } finally {
                    socket.close();
                }
            });
            sender.setDaemon(true);
            sender.start();
            while (!socket.isClosed()) {
                DatagramPacket packet = new DatagramPacket(new byte[4096], 4096);
                socket.receive(packet);
                String message = new String(packet.getData(), 0, packet.getLength(), StandardCharsets.UTF_8);
                System.out.println("Peer: " + message);
                if (message.equalsIgnoreCase("exit")) break;
            }
        } catch (SocketException e) {
            System.out.println("Chat closed: " + e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
