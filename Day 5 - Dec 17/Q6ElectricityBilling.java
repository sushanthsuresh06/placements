// Prepared: 17/12/2026
// The unit price is common to all consumers and can be used by a static bill calculator.
public class Q6ElectricityBilling {
    static class Consumer {
        private static double pricePerUnit = 5.50;
        private final String consumerNumber;
        private final double unitsConsumed;
        Consumer(String consumerNumber, double unitsConsumed) {
            if (unitsConsumed < 0) throw new IllegalArgumentException("Units cannot be negative");
            this.consumerNumber = consumerNumber; this.unitsConsumed = unitsConsumed;
        }
        double calculateBill() { return calculateBillForUnits(unitsConsumed); }
        void displayBill() { System.out.printf("Consumer: %s, Units: %.1f, Bill: ₹%.2f%n", consumerNumber, unitsConsumed, calculateBill()); }
        static void setPricePerUnit(double price) {
            if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
            pricePerUnit = price;
        }
        static double calculateBillForUnits(double units) {
            if (units < 0) throw new IllegalArgumentException("Units cannot be negative");
            return units * pricePerUnit;
        }
    }
    public static void main(String[] args) {
        Consumer a = new Consumer("C101", 120), b = new Consumer("C102", 250);
        System.out.println("Initial rate: ₹5.50 per unit"); a.displayBill(); b.displayBill();
        Consumer.setPricePerUnit(6.25);
        System.out.println("Revised rate: ₹6.25 per unit"); a.displayBill(); b.displayBill();
        System.out.printf("Bill for 80 units without a consumer object: ₹%.2f%n", Consumer.calculateBillForUnits(80));
    }
}
