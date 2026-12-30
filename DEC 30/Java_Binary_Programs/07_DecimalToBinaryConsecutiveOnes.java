import java.util.Scanner;

public class DecimalToBinaryConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative decimal number: ");
        int number = sc.nextInt();

        String binary = Integer.toBinaryString(number);
        int current = 0;
        int maximum = 0;

        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1') {
                current++;
                if (current > maximum) maximum = current;
            } else {
                current = 0;
            }
        }

        System.out.println("Binary equivalent: " + binary);
        System.out.println("Maximum consecutive 1s: " + maximum);

        sc.close();
    }
}
