import java.io.*;
import java.net.*;

public class Server {
    static final int PORT = 3312;

    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(PORT);
            System.out.println("Server started");
            Socket s = ss.accept();
            DataInputStream din = new DataInputStream(s.getInputStream());
            DataOutputStream dout = new DataOutputStream(s.getOutputStream());
            String operation = din.readUTF();
            double a = din.readDouble();
            double b = din.readDouble();
            String result;
            switch (operation) {
                case "+":
                    result = "Result: " + (a + b);
                    break;
                case "-":
                    result = "Result: " + (a - b);
                    break;
                case "*":
                    result = "Result: " + (a * b);
                    break;
                case "/":
                    result = b == 0 ? "Cannot divide by zero" : "Result: " + (a / b);
                    break;
                default:
                    result = "Invalid operation";
            }
            dout.writeUTF(result);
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
