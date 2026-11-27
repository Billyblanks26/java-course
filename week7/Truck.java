/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 7)
 * Date: November 26, 2026
 *
 * Class: Truck.java
 * Description: Subclass of Vehicle representing a cargo truck.
 */
public class Truck extends Vehicle {

    private double payloadCapacityTons;

    public Truck(String make, String model, int year, double fuelLevel, double payloadCapacityTons) {
        super(make, model, year, fuelLevel);
        this.payloadCapacityTons = payloadCapacityTons;
    }

    public double getPayloadCapacityTons() { return payloadCapacityTons; }

    @Override
    public void startEngine() {
        System.out.println("Truck (" + getMake() + " " + getModel() + "): ROOOAR — engine running!");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("  Type: Truck | Payload Capacity: %.1f tonnes%n", payloadCapacityTons);
    }

    /** Truck-specific method. */
    public void loadCargo(double tons) {
        if (tons <= payloadCapacityTons) {
            System.out.printf("Loaded %.1f tonnes onto %s %s.%n", tons, getMake(), getModel());
        } else {
            System.out.printf("Error: %.1f tonnes exceeds capacity of %.1f tonnes.%n",
                    tons, payloadCapacityTons);
        }
    }
}
