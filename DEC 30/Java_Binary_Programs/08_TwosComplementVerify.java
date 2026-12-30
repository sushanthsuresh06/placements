import java.util.Scanner;

public class TwosComplementVerify {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a binary number: ");
        String binary = sc.next();

        // Invert every bit.
        String inverted = "";
        for (int i = 0; i < binary.length(); i++) {
            char bit = binary.charAt(i);
            if (bit != '0' && bit != '1') {
                System.out.println("Invalid binary number.");
                sc.close();
                return;
            }
            inverted += (bit == '0') ? '1' : '0';
        }

        // Add 1 to get the 2's complement.
        String complement = "";
        int carry = 1;
        for (int i = binary.length() - 1; i >= 0; i--) {
            int sum = (inverted.charAt(i) - '0') + carry;
            complement = (sum % 2) + complement;
            carry = sum / 2;
        }

        System.out.println("2's complement (same bit size): " + complement);

        // Adding a number to its 2's complement gives zero modulo 2^n.
        String sumResult = "";
        carry = 0;
        for (int i = binary.length() - 1; i >= 0; i--) {
            int sum = (binary.charAt(i) - '0') + (complement.charAt(i) - '0') + carry;
            sumResult = (sum % 2) + sumResult;
            carry = sum / 2;
        }

        System.out.println("Sum with original (same bit size): " + sumResult);
        System.out.println("Final carry: " + carry);
        System.out.println("Verification: lower bits should be all 0s; final carry is discarded.");

        sc.close();
    }
}
