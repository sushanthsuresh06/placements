abstract class Vehicle {
    private final String registrationNumber;
    protected final double rentalRatePerDay;
    Vehicle(String registrationNumber, double rentalRatePerDay) {
        this.registrationNumber = registrationNumber; this.rentalRatePerDay = rentalRatePerDay;
    }
    abstract double calculateRental(int days);
    final void displayRental(int days) {
        System.out.printf("%s | Days: %d | Rental: %.2f%n",
                          registrationNumber, days, calculateRental(days));
    }
}
class Car extends Vehicle {
    Car(String reg, double rate) { super(reg, rate); }
    @Override double calculateRental(int days) { return days > 0 ? days * rentalRatePerDay + 500 : 0; }
}
class Bike extends Vehicle {
    Bike(String reg, double rate) { super(reg, rate); }
    @Override double calculateRental(int days) { return days > 0 ? days * rentalRatePerDay : 0; }
}
public class Q4_VehicleRentalApplication {
    public static void main(String[] args) {
        Vehicle car = new Car("TN38AB1234", 2000);
        Vehicle bike = new Bike("TN38XY5678", 500);
        car.displayRental(3); bike.displayRental(3);
    }
}