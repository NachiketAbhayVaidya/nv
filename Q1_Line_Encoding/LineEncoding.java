import java.util.Scanner;

public class LineEncoding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter bits: ");
        String bits = sc.nextLine();
        if (!bits.matches("[01]+")) {
            System.out.println("Invalid bits");
            return;
        }
        String[] names = {"Unipolar NRZ", "Polar NRZ", "NRZ Inverted", "Bipolar AMI", "Manchester", "Differential Manchester"};
        for (int mode = 0; mode < names.length; mode++) {
            int level = -1;
            int polarity = 1;
            System.out.print(names[mode] + ": ");
            for (char bit : bits.toCharArray()) {
                int b = bit - '0';
                switch (mode) {
                    case 0:
                        System.out.print(b + " ");
                        break;
                    case 1:
                        System.out.print((b == 1 ? 1 : -1) + " ");
                        break;
                    case 2:
                        if (b == 1) level = -level;
                        System.out.print(level + " ");
                        break;
                    case 3:
                        System.out.print((b == 1 ? polarity : 0) + " ");
                        if (b == 1) polarity = -polarity;
                        break;
                    case 4:
                        System.out.print(b == 1 ? "-+ " : "+- ");
                        break;
                    case 5:
                        if (b == 0) level = -level;
                        System.out.print(level == 1 ? "+- " : "-+ ");
                        level = -level;
                        break;
                }
            }
            System.out.println();
        }
    }
}
