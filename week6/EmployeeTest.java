/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 6)
 * Date: November 26, 2026
 *
 * Program: EmployeeTest.java
 * Description: Tests all three overloaded Employee constructors (constructor
 *              chaining via this()) and the giveRaise() method.
 */
public class EmployeeTest {

    public static void main(String[] args) {
        System.out.println("=== TESTING CONSTRUCTORS ===");

        // Using Constructor 1 (All parameters)
        Employee e1 = new Employee(101, "Alice", 50000.0, "IT");
        e1.displayInfo();

        // Using Constructor 2 (No department specified)
        Employee e2 = new Employee(102, "Bob", 45000.0);
        e2.displayInfo();

        // Using Constructor 3 (Only ID and Name)
        Employee e3 = new Employee(103, "Charlie");
        e3.displayInfo();

        System.out.println("\n=== TESTING METHODS ===");
        e3.giveRaise(5000.0);
        e3.displayInfo();
    }
}
