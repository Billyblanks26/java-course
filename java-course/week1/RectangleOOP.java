/**
 * Demonstrates the Object-Oriented Programming (OOP) approach to modeling
 * a rectangle by bundling private state (fields) and behavior (methods)
 * inside a single class.
 *
 * @author Bill Waweru
 * @date 2026-11-26
 */
public class RectangleOOP {

    // Private fields (attributes) - encapsulated to protect internal state
    private double length;
    private double width;

    /**
     * Parameterized constructor that initializes a new RectangleOOP object.
     *
     * @param length the initial length of the rectangle
     * @param width  the initial width of the rectangle
     */
    public RectangleOOP(double length, double width) {
        // 'this' refers to the current object, distinguishing fields from parameters
        this.length = length;
        this.width = width;
    }

    /**
     * Returns the length of this rectangle.
     *
     * @return the rectangle's length
     */
    public double getLength() {
        return length;
    }

    /**
     * Returns the width of this rectangle.
     *
     * @return the rectangle's width
     */
    public double getWidth() {
        return width;
    }

    /**
     * Calculates and returns the area of this rectangle.
     *
     * @return the area (length * width)
     */
    public double getArea() {
        return length * width;
    }

    /**
     * Calculates and returns the perimeter of this rectangle.
     *
     * @return the perimeter (2 * (length + width))
     */
    public double getPerimeter() {
        return 2 * (length + width);
    }

    /**
     * Entry point of the program. Creates a RectangleOOP instance with
     * length = 5.0 and width = 3.0 and displays its properties.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Instantiate a RectangleOOP object using the parameterized constructor
        RectangleOOP rect = new RectangleOOP(5.0, 3.0);

        // Call methods on the object to access its dimensions and computed values
        System.out.println("OOP Approach:");
        System.out.println("Length: " + rect.getLength());
        System.out.println("Width: " + rect.getWidth());
        System.out.println("Area: " + rect.getArea());
        System.out.println("Perimeter: " + rect.getPerimeter());
    }
}
