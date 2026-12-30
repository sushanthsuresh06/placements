import java.util.Scanner;

public class BinarySubtractionTwoComplement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.next();
        System.out.print("Enter second binary number: ");
        String b = sc.next();

        // Use the same bit size for both numbers.
        int n = Math.max(a.length(), b.length());
        while (a.length() < n) a = "0" + a;
        while (b.length() < n) b = "0" + b;

        // Find 2's complement of b: invert bits, then add 1.
        String inverted = "";
        for (int i = 0; i < n; i++) {
            inverted += (b.charAt(i) == '0') ? '1' : '0';
        }

        String twosComplement = "";
        int carry = 1;
        for (int i = n - 1; i >= 0; i--) {
            int sum = (inverted.charAt(i) - '0') + carry;
            twosComplement = (sum % 2) + twosComplement;
            carry = sum / 2;
        }

        // Add a and the 2's complement of b.
        String result = "";
        carry = 0;
        for (int i = n - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0') + (twosComplement.charAt(i) - '0') + carry;
            result = (sum % 2) + result;
            carry = sum / 2;
        }

        if (carry == 1) {
            System.out.println("Difference: " + result + " (discarded final carry)");
        } else {
            System.out.println("Difference in " + n + "-bit 2's complement: " + result);
            System.out.println("No final carry: result may represent a negative value.");
        }

        sc.close();
    }
}
