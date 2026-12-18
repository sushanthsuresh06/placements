// Question 5: Vehicle overriding and access/final rules
class Vehicle {
    protected void startEngine() {
        System.out.println("Starting a generic vehicle.");
    }

    protected double calculateMileage() {
        return 0.0;
    }

    public void displayVehicleDetails() {
        System.out.println("Generic vehicle.");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle service checklist completed.");
    }
}

class PetrolCar extends Vehicle {
    @Override
    protected void startEngine() {
        System.out.println("Petrol engine ignition started.");
    }

    @Override
    public double calculateMileage() {
        return 18.5; // km/litre
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Petrol car: mileage in km/litre.");
    }
}

class ElectricCar extends Vehicle {
    @Override
    protected void startEngine() {
        System.out.println("Electric motor activated.");
    }

    @Override
    public double calculateMileage() {
        return 6.2; // km/kWh
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Electric car: mileage in km/kWh.");
    }
}

class HybridCar extends Vehicle {
    @Override
    protected void startEngine() {
        System.out.println("Hybrid system selects petrol engine or electric motor.");
    }

    @Override
    public double calculateMileage() {
        return 25.0; // illustrative combined figure; unit depends on stated convention
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Hybrid car: uses petrol and electric power.");
    }
}

public class Question5_VehiclePolymorphism {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new PetrolCar(),
            new ElectricCar(),
            new HybridCar()
        };

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            System.out.println("Mileage: " + vehicle.calculateMileage());
            vehicle.displayVehicleDetails();
            vehicle.serviceVehicle();
            System.out.println();
        }

        System.out.println("Access/final-rule answers:");
        System.out.println("protected startEngine -> private override: INVALID.");
        System.out.println("protected calculateMileage -> public override: VALID.");
        System.out.println("public displayVehicleDetails -> protected override: INVALID.");
        System.out.println("public final serviceVehicle -> overridden method: INVALID.");
    }
}

/*
Proposed changes:
1. protected void startEngine() -> private void startEngine(): INVALID.
   It reduces visibility. Keep protected or widen to public.
2. protected double calculateMileage() -> public double calculateMileage(): VALID.
   Widening visibility is permitted.
3. public void displayVehicleDetails() -> protected void displayVehicleDetails(): INVALID.
   An override cannot reduce public visibility.
4. public final void serviceVehicle() -> public void serviceVehicle(): INVALID as an override.
   A final method cannot be overridden. Remove the child declaration and inherit the method.
*/
