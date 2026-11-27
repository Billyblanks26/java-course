/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 7)
 * Date: November 26, 2026
 *
 * Class hierarchy: Vehicle.java → Car.java / Truck.java / ElectricCar.java
 *
 * Class: Vehicle.java
 * Description: Real-world vehicle hierarchy for the Task 3 deep-dive.
 *              Demonstrates protected vs private field access, super(), and
 *              overriding toString() / displayInfo().
 */
public class Vehicle {

    private String make;
    private String model;
    private int year;
    protected double fuelLevel; // Protected so subclasses can read it directly

    public Vehicle(String make, String model, int year, double fuelLevel) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelLevel = (fuelLevel >= 0 && fuelLevel <= 100) ? fuelLevel : 100.0;
    }

    // Getters
    public String getMake()  { return make; }
    public String getModel() { return model; }
    public int getYear()     { return year; }
    public double getFuelLevel() { return fuelLevel; }

    /** Start the vehicle. Subclasses override for specific startup behaviour. */
    public void startEngine() {
        System.out.println(year + " " + make + " " + model + ": Engine started. Vroom!");
    }

    /** Basic fuel status display. */
    public void displayInfo() {
        System.out.printf("%d %s %s | Fuel: %.1f%%%n", year, make, model, fuelLevel);
    }

    /** Refuel. Valid for petrol/diesel; ElectricCar will override. */
    public void refuel(double amount) {
        fuelLevel = Math.min(100.0, fuelLevel + amount);
        System.out.printf("Refuelled %.1f units. Tank: %.1f%%%n", amount, fuelLevel);
    }
}
