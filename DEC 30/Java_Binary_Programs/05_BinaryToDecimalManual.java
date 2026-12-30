import java.util.Scanner;

public class BinaryToDecimalManual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a binary number: ");
        String binary = sc.next();

        int decimal = 0;
        for (int i = 0; i < binary.length(); i++) {
            char bit = binary.charAt(i);

            if (bit != '0' && bit != '1') {
                System.out.println("Invalid binary number.");
                sc.close();
                return;
            }

            decimal = decimal * 2 + (bit - '0');
        }

        System.out.println("Decimal equivalent: " + decimal);
        sc.close();
    }
}
