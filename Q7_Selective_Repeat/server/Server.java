import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Server {
    static final int PORT = 3307;

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            socket.setSoTimeout(30000);
            int expected = 0;
            Set<Integer> buffered = new HashSet<>();
            boolean dropped = false;
            while (true) {
                DatagramPacket packet = new DatagramPacket(new byte[128], 128);
                socket.receive(packet);
                String message = new String(packet.getData(), 0, packet.getLength(), StandardCharsets.UTF_8);
                if (message.equals("END")) break;
                int frame = Integer.parseInt(message);
                if (frame == 1 && !dropped) {
                    dropped = true;
                    System.out.println("Simulated loss of frame 1");
                    continue;
                }
                int ack;
                if (frame >= expected) buffered.add(frame);
                while (buffered.remove(expected)) {
                    System.out.println("Delivered " + expected++);
                }
                ack = frame;
                byte[] bytes = Integer.toString(ack).getBytes(StandardCharsets.UTF_8);
                socket.send(new DatagramPacket(bytes, bytes.length, packet.getAddress(), packet.getPort()));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
