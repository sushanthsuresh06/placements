// Prepared: 17/12/2026
// The static tax rate is initialized once and shared by every product.
public class Q10ProductInventoryManagement {
    static class Product {
        private static double taxPercentage;
        static {
            taxPercentage = 18.0;
            System.out.println("Inventory system initialized with tax rate 18%.");
        }
        private final String productId, name;
        private final double price;
        Product(String productId, String name, double price) {
            if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
            this.productId = productId; this.name = name; this.price = price;
        }
        double finalPrice() { return calculateFinalPrice(price); }
        void display() { System.out.printf("ID: %s, Product: %s, Base: ₹%.2f, Final: ₹%.2f%n", productId, name, price, finalPrice()); }
        static void setTaxPercentage(double percentage) {
            if (percentage < 0) throw new IllegalArgumentException("Tax cannot be negative");
            taxPercentage = percentage;
        }
        static double calculateFinalPrice(double basePrice) {
            if (basePrice < 0) throw new IllegalArgumentException("Price cannot be negative");
            return basePrice * (1 + taxPercentage / 100.0);
        }
    }
    public static void main(String[] args) {
        Product p1 = new Product("P101", "Keyboard", 1200);
        Product p2 = new Product("P102", "Monitor", 8500);
        System.out.println("Before tax revision:"); p1.display(); p2.display();
        Product.setTaxPercentage(12.0);
        System.out.println("After tax revision to 12%:"); p1.display(); p2.display();
        System.out.printf("Final price for ₹500 without creating a product: ₹%.2f%n", Product.calculateFinalPrice(500));
    }
}
