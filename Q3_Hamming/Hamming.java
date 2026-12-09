import java.util.Scanner;

public class Hamming {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 7 or 8 data bits: ");
        String data = sc.nextLine();
        if (!data.matches("[01]{7,8}")) {
            System.out.println("Invalid data");
            return;
        }
        int r = 0;
        while ((1 << r) < data.length() + r + 1) r++;
        int n = data.length() + r;
        int[] code = new int[n + 1];
        int j = 0;
        for (int i = 1; i <= n; i++) {
            if ((i & (i - 1)) != 0) code[i] = data.charAt(j++) - '0';
        }
        for (int p = 1; p <= n; p *= 2) {
            for (int i = 1; i <= n; i++) {
                if ((i & p) != 0 && i != p) code[p] ^= code[i];
            }
        }
        System.out.println("Encoded: " + format(code));
        System.out.print("Error position (0 for none): ");
        if (!sc.hasNextInt()) return;
        int error = sc.nextInt();
        if (error < 0 || error > n) return;
        if (error != 0) code[error] ^= 1;
        int syndrome = 0;
        for (int i = 1; i <= n; i++) {
            if (code[i] == 1) syndrome ^= i;
        }
        System.out.println("Syndrome: " + syndrome);
        if (syndrome > 0 && syndrome <= n) code[syndrome] ^= 1;
        System.out.println("Corrected: " + format(code));
    }

    static String format(int[] code) {
        StringBuilder result = new StringBuilder();
        for (int i = 1; i < code.length; i++) result.append(code[i]);
        return result.toString();
    }
}
