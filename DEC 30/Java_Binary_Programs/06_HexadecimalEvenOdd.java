import java.util.Scanner;

public class HexadecimalEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.next().toUpperCase();

        char last = hex.charAt(hex.length() - 1);
        int value = Character.digit(last, 16);

        if (value == -1) {
            System.out.println("Invalid hexadecimal number.");
        } else {
            // The last hexadecimal digit determines parity.
            System.out.println("The number is " + (value % 2 == 0 ? "even" : "odd"));
        }

        sc.close();
    }
}
