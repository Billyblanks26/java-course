/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 8)
 * Date: November 26, 2026
 *
 * Program: AbstractDemo.java
 * Description: Demonstrates abstract classes and abstract methods.
 *              An abstract class cannot be instantiated; it defines a contract
 *              that every concrete subclass must fulfil by overriding abstract methods.
 *
 * Hierarchy:
 *   AbstractShape (abstract)
 *       ├── AbstractCircle
 *       ├── AbstractRectangle
 *       └── AbstractTriangle
 */

// ============================================================
// ABSTRACT BASE CLASS
// ============================================================
abstract class AbstractShape {

    protected String color;

    public AbstractShape(String color) {
        this.color = color;
    }

    // Abstract methods — no body; subclasses MUST implement these
    public abstract double calculateArea();
    public abstract double calculatePerimeter();
    public abstract String getShapeType();

    // Concrete method — shared by all subclasses (no override needed)
    public void displayInfo() {
        System.out.printf("%-12s | Color: %-8s | Area: %8.2f | Perimeter: %8.2f%n",
                getShapeType(), color, calculateArea(), calculatePerimeter());
    }
}

// ============================================================
// CONCRETE SUBCLASSES
// ============================================================
class AbstractCircle extends AbstractShape {
    private double radius;

    public AbstractCircle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override public double calculateArea()      { return Math.PI * radius * radius; }
    @Override public double calculatePerimeter() { return 2 * Math.PI * radius; }
    @Override public String getShapeType()       { return "Circle"; }
}

class AbstractRectangle extends AbstractShape {
    private double width, height;

    public AbstractRectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    @Override public double calculateArea()      { return width * height; }
    @Override public double calculatePerimeter() { return 2 * (width + height); }
    @Override public String getShapeType()       { return "Rectangle"; }
}

class AbstractTriangle extends AbstractShape {
    private double a, b, c;

    public AbstractTriangle(String color, double a, double b, double c) {
        super(color);
        this.a = a; this.b = b; this.c = c;
    }

    @Override
    public double calculateArea() {
        double s = calculatePerimeter() / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override public double calculatePerimeter() { return a + b + c; }
    @Override public String getShapeType()       { return "Triangle"; }
}

// ============================================================
// MAIN CLASS
// ============================================================
public class AbstractDemo {

    public static void main(String[] args) {
        System.out.println("=== ABSTRACT CLASS DEMONSTRATION ===\n");

        // Cannot instantiate abstract class:
        // AbstractShape s = new AbstractShape("Red"); // COMPILE ERROR

        // Can instantiate concrete subclasses
        AbstractShape[] shapes = {
            new AbstractCircle("Red",    7.0),
            new AbstractRectangle("Blue", 5.0, 8.0),
            new AbstractTriangle("Green", 3.0, 4.0, 5.0)
        };

        System.out.printf("%-12s | %-16s | %-14s | %s%n",
                "Shape", "Color", "Area", "Perimeter");
        System.out.println("-".repeat(65));

        double totalArea = 0;
        for (AbstractShape shape : shapes) {
            shape.displayInfo();
            totalArea += shape.calculateArea();
        }

        System.out.printf("%nTotal area of all shapes: %.2f%n", totalArea);
    }
}
