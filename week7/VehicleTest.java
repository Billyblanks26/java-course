/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 7)
 * Date: November 26, 2026
 *
 * Program: VehicleTest.java
 * Description: Tests the Vehicle hierarchy (Vehicle -> Car/Truck, Car -> ElectricCar),
 *              runtime polymorphism via a Vehicle[] array, and instanceof downcasting.
 */
public class VehicleTest {

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("           VEHICLE HIERARCHY TESTS");
        System.out.println("====================================================\n");

        Car car = new Car("Toyota", "Corolla", 2024, 75.0, 4);
        car.displayInfo();
        car.startEngine();
        car.refuel(20.0);
        System.out.println();

        Truck truck = new Truck("Isuzu", "FVR", 2022, 60.0, 10.0);
        truck.displayInfo();
        truck.startEngine();
        truck.loadCargo(8.5);
        truck.loadCargo(12.0); // Over capacity
        System.out.println();

        ElectricCar ev = new ElectricCar("Tesla", "Model 3", 2025, 80.0, 4, 500);
        ev.displayInfo();
        ev.startEngine();
        ev.refuel(15.0); // This charges the battery
        System.out.println();

        // ============================================================
        // RUNTIME POLYMORPHISM via Vehicle[] array
        // ============================================================
        System.out.println("====================================================");
        System.out.println("          POLYMORPHISM — Vehicle[] ARRAY");
        System.out.println("====================================================\n");

        Vehicle[] fleet = {
            new Car("Honda", "Civic", 2023, 50.0, 4),
            new Truck("Mercedes", "Actros", 2021, 80.0, 20.0),
            new ElectricCar("BYD", "Atto 3", 2025, 90.0, 4, 420)
        };

        for (Vehicle v : fleet) {
            v.displayInfo();    // Polymorphic dispatch
            v.startEngine();    // Polymorphic dispatch

            if (v instanceof Truck) {
                ((Truck) v).loadCargo(5.0);
            } else if (v instanceof ElectricCar) {
                ((ElectricCar) v).refuel(10.0);
            }
            System.out.println();
        }
    }
}
