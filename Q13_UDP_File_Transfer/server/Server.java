import java.io.*;
import java.net.*;

public class Server {
    static final int PORT = 3316;

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            socket.setSoTimeout(60000);
            int expected = 0;
            int completed = 0;
            FileOutputStream file = null;
            try {
                while (completed < 4) {
                    DatagramPacket packet = new DatagramPacket(new byte[1200], 1200);
                    socket.receive(packet);
                    DataInputStream din = new DataInputStream(new ByteArrayInputStream(packet.getData(), 0, packet.getLength()));
                    int sequence = din.readInt();
                    if (sequence == expected) {
                        int type = din.readByte();
                        if (type == 0) {
                            file = new FileOutputStream("received_" + new File(din.readUTF()).getName());
                        } else if (type == 1 && file != null) {
                            file.write(din.readAllBytes());
                        } else if (type == 2 && file != null) {
                            file.close();
                            file = null;
                            completed++;
                            System.out.println("Received file " + completed);
                        }
                        expected++;
                    }
                    byte[] ack = java.nio.ByteBuffer.allocate(4).putInt(expected - 1).array();
                    socket.send(new DatagramPacket(ack, ack.length, packet.getAddress(), packet.getPort()));
                }
                socket.setSoTimeout(2000);
                try {
                    while (true) {
                        DatagramPacket packet = new DatagramPacket(new byte[1200], 1200);
                        socket.receive(packet);
                        byte[] ack = java.nio.ByteBuffer.allocate(4).putInt(expected - 1).array();
                        socket.send(new DatagramPacket(ack, ack.length, packet.getAddress(), packet.getPort()));
                    }
                } catch (SocketTimeoutException e) {
                    System.out.println("Transfer complete");
                }
            } finally {
                if (file != null) file.close();
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
