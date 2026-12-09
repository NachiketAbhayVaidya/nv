import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class DNSLookup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Hostname, URL or IP: ");
        String input = sc.nextLine().trim();
        try {
            if (input.contains("://")) input = java.net.URI.create(input).getHost();
            if (input == null || input.isEmpty()) throw new IllegalArgumentException("Invalid host");
            for (InetAddress address : InetAddress.getAllByName(input)) {
                System.out.println("IP: " + address.getHostAddress());
                System.out.println("Hostname: " + address.getCanonicalHostName());
            }
        } catch (UnknownHostException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
