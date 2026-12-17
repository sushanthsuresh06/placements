// Prepared: 17/12/2026
// Each cart has an individual count; the static count tracks all customers' carts.
public class Q5OnlineShoppingCart {
    static class CustomerCart {
        private static int totalProductsAcrossCarts = 0;
        private final String customerName;
        private int productCount = 0;
        CustomerCart(String customerName) { this.customerName = customerName; }
        void addProducts(int quantity) {
            if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");
            productCount += quantity; totalProductsAcrossCarts += quantity;
        }
        void display() { System.out.println(customerName + " cart: " + productCount + " products"); }
        static int getTotalProductsAcrossCarts() { return totalProductsAcrossCarts; }
    }
    public static void main(String[] args) {
        CustomerCart c1 = new CustomerCart("Anu"), c2 = new CustomerCart("Bala"), c3 = new CustomerCart("Charan");
        c1.addProducts(3); c2.addProducts(5); c3.addProducts(2);
        c1.display(); c2.display(); c3.display();
        System.out.println("Products across all carts: " + CustomerCart.getTotalProductsAcrossCarts());
    }
}
