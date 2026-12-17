// Prepared: 17/12/2026
// Static count tracks all registered vehicles; static comparison checks category names.
public class Q7VehicleRentalManagement {
    static class Vehicle {
        private static int totalVehicles = 0;
        private final String registrationNumber;
        private final String type;
        Vehicle(String registrationNumber, String type) {
            this.registrationNumber = registrationNumber; this.type = type; totalVehicles++;
        }
        void display() { System.out.println("Registration: " + registrationNumber + ", Type: " + type); }
        static int getTotalVehicles() { return totalVehicles; }
        static boolean sameCategory(Vehicle first, Vehicle second) {
            if (first == null || second == null) return false;
            return first.type.equalsIgnoreCase(second.type);
        }
    }
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN38AB1234", "Car");
        Vehicle v2 = new Vehicle("TN37CD5678", "Car");
        Vehicle v3 = new Vehicle("TN66EF9012", "Bike");
        v1.display(); v2.display(); v3.display();
        System.out.println("Total vehicles: " + Vehicle.getTotalVehicles());
        System.out.println("v1 and v2 same category? " + Vehicle.sameCategory(v1, v2));
        System.out.println("v1 and v3 same category? " + Vehicle.sameCategory(v1, v3));
    }
}
