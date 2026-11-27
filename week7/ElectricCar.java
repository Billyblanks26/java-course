/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 7)
 * Date: November 26, 2026
 *
 * Class: ElectricCar.java
 * Description: Subclass of Car (multi-level inheritance: Vehicle -> Car -> ElectricCar).
 *              Demonstrates how a grandchild class overrides behaviour from two levels up.
 */
public class ElectricCar extends Car {

    private double batteryLevel; // 0 to 100%
    private int rangeKm;

    public ElectricCar(String make, String model, int year,
                       double batteryLevel, int numberOfDoors, int rangeKm) {
        super(make, model, year, 0.0, numberOfDoors); // Fuel level 0 — electric has no petrol
        this.batteryLevel = (batteryLevel >= 0 && batteryLevel <= 100) ? batteryLevel : 100.0;
        this.rangeKm = rangeKm;
    }

    public double getBatteryLevel() { return batteryLevel; }
    public int getRangeKm()         { return rangeKm; }

    /** Override: electric cars start silently. */
    @Override
    public void startEngine() {
        System.out.println("ElectricCar (" + getMake() + " " + getModel()
                + "): Powered on silently. 100% electric!");
    }

    /** Override: electric cars don't refuel — they recharge. */
    @Override
    public void refuel(double amount) {
        batteryLevel = Math.min(100.0, batteryLevel + amount);
        System.out.printf("Charged %.1f%% battery. Battery: %.1f%%%n", amount, batteryLevel);
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // Calls Car's displayInfo() -> Vehicle's displayInfo()
        System.out.printf("  Type: Electric | Battery: %.1f%% | Range: %d km%n",
                batteryLevel, rangeKm);
    }
}
