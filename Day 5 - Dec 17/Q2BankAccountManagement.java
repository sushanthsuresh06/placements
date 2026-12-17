// Prepared: 17/12/2026
// The static interest rate is shared by all accounts; static methods need no object.
public class Q2BankAccountManagement {
    static class SavingsAccount {
        private static double annualInterestRate = 6.0;
        private final String accountNumber;
        private final double balance;
        SavingsAccount(String accountNumber, double balance) {
            this.accountNumber = accountNumber; this.balance = balance;
        }
        double calculateInterest() { return balance * annualInterestRate / 100.0; }
        void display() {
            System.out.printf("Account: %s, Balance: ₹%.2f, Interest at %.2f%%: ₹%.2f%n",
                accountNumber, balance, annualInterestRate, calculateInterest());
        }
        static void setAnnualInterestRate(double rate) {
            if (rate < 0) throw new IllegalArgumentException("Rate cannot be negative");
            annualInterestRate = rate;
        }
        static double calculateInterestFor(double balance) { return balance * annualInterestRate / 100.0; }
    }
    public static void main(String[] args) {
        SavingsAccount a = new SavingsAccount("SA1001", 10000);
        SavingsAccount b = new SavingsAccount("SA1002", 25000);
        System.out.println("Before rate revision:"); a.display(); b.display();
        SavingsAccount.setAnnualInterestRate(7.5);
        System.out.println("After rate revision:"); a.display(); b.display();
        System.out.printf("Interest on ₹5000 without an account object: ₹%.2f%n",
            SavingsAccount.calculateInterestFor(5000));
    }
}
