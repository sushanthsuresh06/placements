// Question 2: Overriding rules applied to bank withdrawals
import java.io.IOException;

class BankAccount {
    protected String accountNumber;
    protected double balance;

    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Base declaration used to demonstrate checked-exception rules.
    protected double withdraw(double amount) throws IOException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
        if (amount > balance) {
            System.out.println("Withdrawal rejected: insufficient balance.");
            return balance;
        }
        balance -= amount;
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    private static final double MINIMUM_BALANCE = 5000.0;

    SavingsAccount(String number, double balance) {
        super(number, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal rejected: amount must be positive.");
        } else if (balance - amount < MINIMUM_BALANCE) {
            System.out.println("Savings withdrawal rejected: ₹5,000 minimum balance must remain.");
        } else {
            balance -= amount;
        }
        return balance;
    }
}

class CurrentAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = 50000.0;

    CurrentAccount(String number, double balance) {
        super(number, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal rejected: amount must be positive.");
        } else if (balance - amount < -OVERDRAFT_LIMIT) {
            System.out.println("Current-account withdrawal rejected: overdraft limit exceeded.");
        } else {
            balance -= amount;
        }
        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {
    private static final double EXTRA_WITHDRAWAL_BENEFIT = 2000.0;

    SeniorCitizenAccount(String number, double balance) {
        super(number, balance);
    }

    @Override
    public double withdraw(double amount) {
        // Interpretation of the stated benefit: the account may go up to ₹2,000
        // below zero. If the institution means a different benefit, change this rule.
        if (amount <= 0) {
            System.out.println("Withdrawal rejected: amount must be positive.");
        } else if (balance - amount < -EXTRA_WITHDRAWAL_BENEFIT) {
            System.out.println("Senior-citizen withdrawal rejected: benefit limit exceeded.");
        } else {
            balance -= amount;
        }
        return balance;
    }
}

public class Question2_BankWithdrawal {
    public static void main(String[] args) {
        BankAccount[] accounts = {
            new SavingsAccount("S-100", 20000),
            new CurrentAccount("C-200", 10000),
            new SeniorCitizenAccount("SC-300", 15000)
        };
        double[] amounts = {12000, 40000, 16000};

        for (int i = 0; i < accounts.length; i++) {
            BankAccount account = accounts[i];
            try {
                double remaining = account.withdraw(amounts[i]);
                System.out.printf("%s remaining balance: ₹%.2f%n",
                        account.accountNumber, remaining);
            } catch (IOException ex) {
                System.out.println("Bank operation failed: " + ex.getMessage());
            }
        }

        System.out.println("\\nOverriding-rule answers:");
        System.out.println("double -> int return: invalid for this primitive return type.");
        System.out.println("Base throws IOException; child throws Exception: invalid (broader checked exception).");
        System.out.println("protected -> public: valid (visibility widened).");
        System.out.println("double parameter -> int parameter: overload, not override.");
    }
}

/*
Rules:
1. Return type: a primitive return type must match exactly; double cannot be replaced by int.
   Covariant return types are permitted only for reference types.
2. Checked exceptions: an override cannot add a broader/new checked exception.
   It may throw the same, narrower checked exception, or no checked exception.
3. Visibility: an override may widen access, never reduce it.
4. Parameters: parameter types must match to override. withdraw(int) is a separate overload
   from withdraw(double), even if the names match.
*/
