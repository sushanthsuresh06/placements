abstract class BankAccount {
    public static final double MINIMUM_BALANCE = 1000.0;
    private final String accountNumber;
    protected double balance;
    BankAccount(String accountNumber, double openingBalance) {
        this.accountNumber = accountNumber; this.balance = openingBalance;
    }
    final void deposit(double amount) {
        if (amount > 0) balance += amount; else System.out.println("Invalid deposit.");
    }
    abstract void withdraw(double amount);
    final void displayBalance() {
        System.out.printf("Account: %s | Balance: %.2f%n", accountNumber, balance);
    }
}
class SavingsAccount extends BankAccount {
    SavingsAccount(String number, double opening) { super(number, opening); }
    @Override void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MINIMUM_BALANCE) balance -= amount;
        else System.out.println("Savings withdrawal denied: minimum balance must be maintained.");
    }
}
class CurrentAccount extends BankAccount {
    private final double overdraftLimit;
    CurrentAccount(String number, double opening, double overdraftLimit) {
        super(number, opening); this.overdraftLimit = overdraftLimit;
    }
    @Override void withdraw(double amount) {
        if (amount > 0 && balance - amount >= -overdraftLimit) balance -= amount;
        else System.out.println("Current account withdrawal denied: overdraft limit exceeded.");
    }
}
public class Q2_SecureBankingSystem {
    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount("SAV1001", 5000);
        BankAccount current = new CurrentAccount("CUR2001", 2000, 5000);
        savings.deposit(500); savings.withdraw(1000); savings.displayBalance();
        current.deposit(1000); current.withdraw(6000); current.displayBalance();
        System.out.println("Fixed minimum balance: " + BankAccount.MINIMUM_BALANCE);
    }
}