import java.util.Scanner;

public class LineEncoding {
    static void draw(String bits, int[] signal) {
        System.out.print("     ");
        for (char bit : bits.toCharArray()) {
            System.out.print("   " + bit + "    ");
        }
        System.out.println();

        for (int row = 1; row >= -1; row--) {
            System.out.printf("%3d  ", row);
            for (int i = 0; i < signal.length; i++) {
                int current = signal[i];
                int previous = i == 0 ? current : signal[i - 1];
                char edge = ' ';
                if (previous != current && row >= Math.min(previous, current)
                        && row <= Math.max(previous, current)) {
                    edge = row == previous || row == current ? '+' : '|';
                } else if (row == current) {
                    edge = '-';
                }
                System.out.print(edge);
                System.out.print(row == current ? "---" : "   ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter bits: ");
        String bits = sc.nextLine().trim();
        if (!bits.matches("[01]+")) {
            System.out.println("Invalid bits");
            sc.close();
            return;
        }

        String[] names = {"Unipolar NRZ", "Polar NRZ", "NRZ Inverted",
                "Bipolar AMI", "Manchester", "Differential Manchester"};

        for (int mode = 0; mode < names.length; mode++) {
            int[] signal = new int[bits.length() * 2];
            int level = -1;
            int polarity = 1;

            for (int i = 0; i < bits.length(); i++) {
                int b = bits.charAt(i) - '0';
                int first = 0;
                int second = 0;
                switch (mode) {
                    case 0:
                        first = second = b;
                        break;
                    case 1:
                        first = second = b == 1 ? 1 : -1;
                        break;
                    case 2:
                        if (b == 1) {
                            level = -level;
                        }
                        first = second = level;
                        break;
                    case 3:
                        first = second = b == 1 ? polarity : 0;
                        if (b == 1) {
                            polarity = -polarity;
                        }
                        break;
                    case 4:
                        first = b == 1 ? -1 : 1;
                        second = -first;
                        break;
                    case 5:
                        if (b == 0) {
                            level = -level;
                        }
                        first = level;
                        second = -level;
                        level = second;
                        break;
                }
                signal[2 * i] = first;
                signal[2 * i + 1] = second;
            }
            System.out.println("\n" + names[mode]);
            draw(bits, signal);
        }
        sc.close();
    }
}
