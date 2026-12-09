import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    static final int PORT = 3318;

    public static void main(String[] args) {
        try (ServerSocket ss = new ServerSocket(PORT); Socket s = ss.accept();
             DataInputStream din = new DataInputStream(s.getInputStream());
             DataOutputStream dout = new DataOutputStream(s.getOutputStream())) {
            Thread sender = new Thread(() -> {
                Scanner sc = new Scanner(System.in);
                try {
                    while (sc.hasNextLine()) {
                        String message = sc.nextLine();
                        dout.writeUTF(message);
                        dout.flush();
                        if (message.equalsIgnoreCase("exit")) break;
                    }
                    s.shutdownOutput();
                } catch (IOException e) {
                    System.out.println("Chat closed");
                }
            });
            sender.setDaemon(true);
            sender.start();
            while (true) {
                String message = din.readUTF();
                System.out.println("Peer: " + message);
                if (message.equalsIgnoreCase("exit")) break;
            }
        } catch (EOFException e) {
            System.out.println("Peer disconnected");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
