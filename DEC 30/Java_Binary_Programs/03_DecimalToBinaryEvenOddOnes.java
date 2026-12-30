import java.util.Scanner;

public class DecimalToBinaryEvenOddOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative decimal number: ");
        int number = sc.nextInt();

        String binary = Integer.toBinaryString(number);
        int ones = 0;

        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1') {
                ones++;
            }
        }

        System.out.println("Binary equivalent: " + binary);
        System.out.println("Number of 1s: " + ones);
        System.out.println("Count of 1s is " + (ones % 2 == 0 ? "even" : "odd"));

        sc.close();
    }
}
