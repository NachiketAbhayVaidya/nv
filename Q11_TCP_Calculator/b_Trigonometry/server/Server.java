import java.io.*;
import java.net.*;

public class Server {
    static final int PORT = 3313;

    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(PORT);
            System.out.println("Server started");
            Socket s = ss.accept();
            DataInputStream din = new DataInputStream(s.getInputStream());
            DataOutputStream dout = new DataOutputStream(s.getOutputStream());
            String operation = din.readUTF();
            double angle = Math.toRadians(din.readDouble());
            String result;
            switch (operation) {
                case "sin":
                    result = "Result: " + Math.sin(angle);
                    break;
                case "cos":
                    result = "Result: " + Math.cos(angle);
                    break;
                case "tan":
                    result = Math.abs(Math.cos(angle)) < 1e-12 ? "Undefined" : "Result: " + Math.tan(angle);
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
