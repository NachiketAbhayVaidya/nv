import java.io.*;
import java.net.*;
import java.util.*;

public class Client {
    static final int PORT = 3316;

    private static int sequence = 0;

    static void send(DatagramSocket socket, int type, String name, byte[] data) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        DataOutputStream dout = new DataOutputStream(buffer);
        dout.writeInt(sequence);
        dout.writeByte(type);
        if (type == 0) dout.writeUTF(name);
        if (type == 1) dout.write(data);
        byte[] bytes = buffer.toByteArray();
        for (int attempt = 0; attempt < 10; attempt++) {
            socket.send(new DatagramPacket(bytes, bytes.length, InetAddress.getLoopbackAddress(), PORT));
            try {
                DatagramPacket ack = new DatagramPacket(new byte[4], 4);
                socket.receive(ack);
                if (ack.getLength() == 4 && java.nio.ByteBuffer.wrap(ack.getData()).getInt() == sequence) {
                    sequence++;
                    return;
                }
            } catch (SocketTimeoutException e) {
                System.out.println("Retrying packet " + sequence);
            }
        }
        throw new IOException("No acknowledgement");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (DatagramSocket socket = new DatagramSocket()) {
            socket.setSoTimeout(500);
            for (String type : new String[]{"script", "text", "audio", "video"}) {
                System.out.print("Path to " + type + " file: ");
                File file = new File(sc.nextLine());
                try (FileInputStream input = new FileInputStream(file)) {
                    send(socket, 0, file.getName(), new byte[0]);
                    byte[] buffer = new byte[1024];
                    int n;
                    while ((n = input.read(buffer)) != -1) {
                        send(socket, 1, "", Arrays.copyOf(buffer, n));
                    }
                    send(socket, 2, "", new byte[0]);
                    System.out.println("Sent " + file.getName());
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
