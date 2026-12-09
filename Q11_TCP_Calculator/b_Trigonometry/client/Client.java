import java.io.*;
import java.net.*;
import java.util.*;

public class Client {
    static final int PORT = 3313;

    public static void main(String[] args) {
        try {
            Socket s = new Socket("127.0.0.1", PORT);
            DataInputStream din = new DataInputStream(s.getInputStream());
            DataOutputStream dout = new DataOutputStream(s.getOutputStream());
            Scanner sc = new Scanner(System.in);
            System.out.print("Operation (sin/cos/tan): ");
            String operation = sc.nextLine();
            System.out.print("Angle in degrees: ");
            double angle = Double.parseDouble(sc.nextLine());
            dout.writeUTF(operation);
            dout.writeDouble(angle);
            dout.flush();
            System.out.println(din.readUTF());
            dout.close();
            din.close();
            s.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
