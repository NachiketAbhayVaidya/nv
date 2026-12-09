import java.util.Scanner;
import java.util.StringJoiner;

public class PacketAnalysis {
    private static int u(byte[] data, int i) {
        return data[i] & 255;
    }

    private static int word(byte[] data, int i) {
        return u(data, i) * 256 + u(data, i + 1);
    }

    static String address(byte[] data, int offset, int count, boolean mac) {
        StringJoiner result = new StringJoiner(mac ? ":" : ".");
        for (int i = 0; i < count; i++) {
            result.add(mac ? String.format("%02X", u(data, offset + i)) : Integer.toString(u(data, offset + i)));
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Paste Ethernet frame hex bytes (one line):");
        String hex = sc.nextLine().replaceAll("\\s+", "");
        if (!hex.matches("[0-9a-fA-F]+") || hex.length() % 2 != 0) {
            System.out.println("Invalid hex");
            return;
        }
        byte[] data = new byte[hex.length() / 2];
        for (int i = 0; i < data.length; i++) data[i] = (byte) Integer.parseInt(hex.substring(i * 2, i * 2 + 2), 16);
        try {
            System.out.println("Ethernet destination: " + address(data, 0, 6, true));
            System.out.println("Ethernet source: " + address(data, 6, 6, true));
            int type = word(data, 12);
            System.out.printf("EtherType: %04X%n", type);
            if (type != 0x0800) return;
            int ip = 14;
            int header = (u(data, ip) & 15) * 4;
            if (header < 20 || (u(data, ip) >> 4) != 4) throw new IllegalArgumentException("Invalid IPv4 header");
            int protocol = u(data, ip + 9);
            System.out.println("IPv4 source: " + address(data, ip + 12, 4, false));
            System.out.println("IPv4 destination: " + address(data, ip + 16, 4, false));
            System.out.println("TTL: " + u(data, ip + 8) + ", protocol: " + protocol);
            System.out.println("IP total length: " + word(data, ip + 2));
            if ((word(data, ip + 6) & 8191) != 0) return;
            int transport = ip + header;
            if (protocol == 6 || protocol == 17) {
                System.out.println(protocol == 6 ? "TCP" : "UDP");
                System.out.println("Source port: " + word(data, transport));
                System.out.println("Destination port: " + word(data, transport + 2));
                if (protocol == 17) {
                    System.out.println("UDP length: " + word(data, transport + 4));
                    System.out.println("Checksum: " + word(data, transport + 6));
                } else {
                    System.out.println("Sequence: " + Integer.toUnsignedLong(java.nio.ByteBuffer.wrap(data, transport + 4, 4).getInt()));
                    System.out.println("Acknowledgement: " + Integer.toUnsignedLong(java.nio.ByteBuffer.wrap(data, transport + 8, 4).getInt()));
                    System.out.printf("Flags: %02X%n", u(data, transport + 13));
                }
            }
        } catch (IndexOutOfBoundsException | IllegalArgumentException e) {
            System.out.println("Truncated or invalid frame");
        }
    }
}
