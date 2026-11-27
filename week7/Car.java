/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 7)
 * Date: November 26, 2026
 *
 * Class: Car.java
 * Description: Subclass of Vehicle representing a passenger car.
 */
public class Car extends Vehicle {

    private int numberOfDoors;

    public Car(String make, String model, int year, double fuelLevel, int numberOfDoors) {
        super(make, model, year, fuelLevel);
        this.numberOfDoors = numberOfDoors;
    }

    public int getNumberOfDoors() { return numberOfDoors; }

    @Override
    public void startEngine() {
        System.out.println("Car (" + getMake() + " " + getModel() + "): Click-click-vroom!");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Type: Car | Doors: " + numberOfDoors);
    }
}
