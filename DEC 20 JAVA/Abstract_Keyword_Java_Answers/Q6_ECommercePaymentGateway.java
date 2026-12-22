abstract class Payment {
    private final String transactionId;
    protected final double amount;
    Payment(String transactionId, double amount) { this.transactionId = transactionId; this.amount = amount; }
    final boolean validateTransaction() {
        return transactionId != null && !transactionId.isBlank() && amount > 0;
    }
    abstract void processPayment();
    final void execute() {
        if (validateTransaction()) processPayment();
        else System.out.println("Transaction validation failed.");
    }
}
class CreditCardPayment extends Payment {
    CreditCardPayment(String id, double amount) { super(id, amount); }
    @Override void processPayment() { System.out.printf("Credit card payment processed: %.2f%n", amount); }
}
class UPIPayment extends Payment {
    UPIPayment(String id, double amount) { super(id, amount); }
    @Override void processPayment() { System.out.printf("UPI payment processed: %.2f%n", amount); }
}
class NetBankingPayment extends Payment {
    NetBankingPayment(String id, double amount) { super(id, amount); }
    @Override void processPayment() { System.out.printf("Net banking payment processed: %.2f%n", amount); }
}
public class Q6_ECommercePaymentGateway {
    public static void main(String[] args) {
        Payment[] payments = { new CreditCardPayment("TX101", 1500),
            new UPIPayment("TX102", 750), new NetBankingPayment("TX103", 2400) };
        for (Payment p : payments) p.execute();
    }
}