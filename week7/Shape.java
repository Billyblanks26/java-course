/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 7)
 * Date: November 26, 2026
 *
 * Class hierarchy: Shape.java → Circle.java / Rectangle.java / Triangle.java
 *
 * Class: Shape.java
 * Description: Abstract-style base class for the Task 4 real-world OOP system.
 *              calculateArea() and calculatePerimeter() are overridden by all subclasses.
 */
public class Shape {

    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    /** To be overridden. Returns the area of the shape. */
    public double calculateArea() {
        return 0.0; // Default; subclasses override
    }

    /** To be overridden. Returns the perimeter of the shape. */
    public double calculatePerimeter() {
        return 0.0; // Default; subclasses override
    }

    public void displayInfo() {
        System.out.printf("Color: %s | Area: %.2f | Perimeter: %.2f%n",
                color, calculateArea(), calculatePerimeter());
    }
}
