import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Client {
    static final int PORT = 3306;

    static void send(DatagramSocket socket, String message) throws IOException {
        byte[] bytes = message.getBytes(StandardCharsets.UTF_8);
        socket.send(new DatagramPacket(bytes, bytes.length, InetAddress.getLoopbackAddress(), PORT));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of frames (1-100): ");
        if (!sc.hasNextInt()) return;
        int total = sc.nextInt();
        if (total < 1 || total > 100) return;
        try (DatagramSocket socket = new DatagramSocket()) {
            socket.setSoTimeout(500);
            boolean[] acked = new boolean[total];
            int base = 0;
            int attempts = 0;
            while (base < total && attempts++ < 300) {
                int end = Math.min(total, base + 4);
                for (int i = base; i < end; i++) {
                    if (!acked[i]) {
                        send(socket, Integer.toString(i));
                        System.out.println("Sent frame " + i);
                    }
                }
                while (true) {
                    try {
                        DatagramPacket packet = new DatagramPacket(new byte[128], 128);
                        socket.receive(packet);
                        int ack = Integer.parseInt(new String(packet.getData(), 0, packet.getLength(), StandardCharsets.UTF_8));
                        if (ack >= 0 && ack < total) {
                            for (int i = 0; i <= ack; i++) {
                                acked[i] = true;
                            }
                        }
                        while (base < total && acked[base]) base++;
                        if (base >= end) break;
                    } catch (SocketTimeoutException e) {
                        System.out.println("Timeout: retransmitting missing frames");
                        break;
                    }
                }
            }
            send(socket, "END");
            System.out.println(base == total ? "All frames acknowledged" : "Transfer failed");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
