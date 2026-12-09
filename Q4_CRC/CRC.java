import java.util.Scanner;

public class CRC {
    static String remainder(String bits, String generator) {
        char[] work = bits.toCharArray();
        for (int i = 0; i <= work.length - generator.length(); i++) {
            if (work[i] == '1') {
                for (int j = 0; j < generator.length(); j++) {
                    work[i + j] = work[i + j] == generator.charAt(j) ? '0' : '1';
                }
            }
        }
        return new String(work, work.length - generator.length() + 1, generator.length() - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Data: ");
        String data = sc.nextLine();
        System.out.print("Generator: ");
        String g = sc.nextLine();
        if (!data.matches("[01]+") || !g.matches("1[01]*1")) {
            System.out.println("Invalid input");
            return;
        }
        String code = data + remainder(data + "0".repeat(g.length() - 1), g);
        System.out.println("Codeword: " + code);
        System.out.print("Received codeword: ");
        String received = sc.nextLine();
        if (!received.matches("[01]+") || received.length() != code.length()) return;
        if (!remainder(received, g).contains("1")) {
            System.out.println("No error detected");
            return;
        }
        System.out.println("Error detected");
        String candidate = null;
        int count = 0;
        for (int i = 0; i < received.length(); i++) {
            char[] trial = received.toCharArray();
            trial[i] = trial[i] == '1' ? '0' : '1';
            String value = new String(trial);
            if (!remainder(value, g).contains("1")) {
                candidate = value;
                count++;
            }
        }
        System.out.println(count == 1 ? "Possible single-bit correction: " + candidate : "Retransmission required");
    }
}
