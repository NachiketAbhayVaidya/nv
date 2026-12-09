import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    static final int PORT = 3310;

    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(PORT);
            System.out.println("Server started");
            Socket s = ss.accept();
            DataInputStream din = new DataInputStream(s.getInputStream());
            DataOutputStream dout = new DataOutputStream(s.getOutputStream());
            System.out.println("Client: " + din.readUTF());
            Scanner sc = new Scanner(System.in);
            System.out.print("Reply: ");
            dout.writeUTF(sc.nextLine());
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
