/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 7)
 * Date: November 26, 2026
 *
 * Program: ShapeTest.java
 * Description: Tests all three Shape subclasses individually and via a Shape[]
 *              array for runtime polymorphism. Finds the shape with the largest area.
 */
public class ShapeTest {

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("             SHAPE HIERARCHY TESTS");
        System.out.println("====================================================\n");

        Circle c = new Circle("Red", 7.0);
        c.displayInfo();

        Rectangle r = new Rectangle("Blue", 5.0, 8.0);
        r.displayInfo();

        Triangle t = new Triangle("Green", 3.0, 4.0, 5.0);
        t.displayInfo();

        // ============================================================
        // POLYMORPHISM — Shape[] array
        // ============================================================
        System.out.println("\n====================================================");
        System.out.println("          POLYMORPHISM — Shape[] ARRAY");
        System.out.println("====================================================\n");

        Shape[] shapes = {
            new Circle("Yellow", 5.0),
            new Rectangle("Purple", 6.0, 9.0),
            new Triangle("Orange", 7.0, 8.0, 9.0)
        };

        Shape largest = shapes[0];
        for (Shape shape : shapes) {
            shape.displayInfo();  // Calls correct overridden version at runtime
            if (shape.calculateArea() > largest.calculateArea()) {
                largest = shape;
            }
        }

        System.out.println("\nLargest shape by area:");
        largest.displayInfo();
    }
}
