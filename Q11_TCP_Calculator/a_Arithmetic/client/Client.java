import java.io.*;
import java.net.*;
import java.util.*;

public class Client {
    static final int PORT = 3312;

    public static void main(String[] args) {
        try {
            Socket s = new Socket("127.0.0.1", PORT);
            DataInputStream din = new DataInputStream(s.getInputStream());
            DataOutputStream dout = new DataOutputStream(s.getOutputStream());
            Scanner sc = new Scanner(System.in);
            System.out.print("First number: ");
            double a = Double.parseDouble(sc.nextLine());
            System.out.print("Operator: ");
            String operation = sc.nextLine();
            System.out.print("Second number: ");
            double b = Double.parseDouble(sc.nextLine());
            dout.writeUTF(operation);
            dout.writeDouble(a);
            dout.writeDouble(b);
            dout.flush();
            System.out.println("Server says: " + din.readUTF());
            dout.close();
            din.close();
            s.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
