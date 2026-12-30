       import java.util.Scanner;

public class BinaryAdditionOverflow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter fixed bit size: ");
        int bits = sc.nextInt();
        System.out.print("Enter first binary number: ");
        String a = sc.next();
        System.out.print("Enter second binary number: ");
        String b = sc.next();

        if (bits <= 0 || a.length() > bits || b.length() > bits) {
            System.out.println("Invalid input for the given bit size.");
            sc.close();
            return;
        }

        while (a.length() < bits) a = "0" + a;
        while (b.length() < bits) b = "0" + b;

        String result = "";
        int carry = 0;

        for (int i = bits - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0') + (b.charAt(i) - '0') + carry;
            result = (sum % 2) + result;
            carry = sum / 2;
        }

        System.out.println("Fixed-size sum: " + result);
        System.out.println("Unsigned overflow: " + (carry == 1 ? "Yes" : "No"));

        sc.close();
    }
}
