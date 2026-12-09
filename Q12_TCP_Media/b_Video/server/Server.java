import java.io.*;
import java.net.*;

public class Server {
    static final int PORT = 3315;

    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(PORT);
            System.out.println("Server started");
            Socket s = ss.accept();
            DataInputStream din = new DataInputStream(s.getInputStream());
            DataOutputStream dout = new DataOutputStream(s.getOutputStream());
            String name = new File(din.readUTF()).getName();
            long size = din.readLong();
            if (size < 0) throw new IOException("Invalid size");
            try (FileOutputStream file = new FileOutputStream("received_" + name)) {
                byte[] buffer = new byte[8192];
                while (size > 0) {
                    int n = din.read(buffer, 0, (int) Math.min(size, buffer.length));
                    if (n < 0) throw new EOFException("Incomplete file");
                    file.write(buffer, 0, n);
                    size -= n;
                }
            }
            dout.writeUTF("File received: " + name);
            dout.flush();
            dout.close();
            din.close();
            s.close();
            ss.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
