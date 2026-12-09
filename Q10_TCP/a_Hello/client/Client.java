import java.io.*;
import java.net.*;
import java.util.*;

public class Client {
    static final int PORT = 3310;

    public static void main(String[] args) {
        try {
            Socket s = new Socket("127.0.0.1", PORT);
            DataInputStream din = new DataInputStream(s.getInputStream());
            DataOutputStream dout = new DataOutputStream(s.getOutputStream());
            Scanner sc = new Scanner(System.in);
            System.out.print("Message: ");
            dout.writeUTF(sc.nextLine());
            dout.flush();
            System.out.println("Server: " + din.readUTF());
            dout.close();
            din.close();
            s.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
