/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 6)
 * Date: November 26, 2026
 *
 * Class: Employee.java
 * Description: Demonstrates the 'this' keyword for resolving field/parameter
 *              name collisions and constructor chaining using this(...).
 */
public class Employee {

    // Private fields
    private int id;
    private String name;
    private double salary;
    private String department;

    // CONSTRUCTOR 1: Master Constructor (takes all arguments)
    public Employee(int id, String name, double salary, String department) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    // CONSTRUCTOR 2: Overloaded (defaults department to "Unassigned")
    public Employee(int id, String name, double salary) {
        this(id, name, salary, "Unassigned");
    }

    // CONSTRUCTOR 3: Overloaded (defaults salary to 25000.0 and chains to Constructor 2)
    public Employee(int id, String name) {
        this(id, name, 25000.0);
    }

    // METHODS
    public void giveRaise(double amount) {
        if (amount > 0) {
            this.salary += amount;
            System.out.println(name + " received a raise. New salary: " + this.salary);
        }
    }

    public void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + name
                + " | Salary: " + salary + " | Dept: " + department);
    }
}
