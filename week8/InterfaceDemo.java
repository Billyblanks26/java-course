/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 8)
 * Date: November 26, 2026
 *
 * Program: InterfaceDemo.java
 * Description: Demonstrates interfaces — pure contracts with abstract methods
 *              (and optional default/static methods from Java 8+).
 *              A class can implement multiple interfaces; an abstract class cannot
 *              be multiply inherited. This shows the key difference.
 *
 * Interfaces defined here:
 *   Drawable  — anything that can be drawn on screen
 *   Resizable — anything that can be resized
 *   Saveable  — anything that can be saved
 *
 * Classes:
 *   DrawableCircle implements Drawable, Resizable
 *   Document    implements Drawable, Saveable
 */

// ============================================================
// INTERFACES
// ============================================================
interface Drawable {
    void draw();                        // Abstract method
    default void showBorder() {         // Default method (Java 8+)
        System.out.println("  Showing border around drawn object.");
    }
}

interface Resizable {
    void resize(double factor);
    double getSize();
}

interface Saveable {
    void save(String filename);
    void load(String filename);
    static String getSupportedFormats() {   // Static interface method (Java 8+)
        return ".docx, .pdf, .txt";
    }
}

// ============================================================
// CLASS IMPLEMENTING MULTIPLE INTERFACES
// ============================================================
class DrawableCircle implements Drawable, Resizable {
    private String color;
    private double radius;

    public DrawableCircle(String color, double radius) {
        this.color = color;
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.printf("Drawing a %s circle with radius %.2f%n", color, radius);
    }

    @Override
    public void resize(double factor) {
        radius *= factor;
        System.out.printf("Resized circle. New radius: %.2f%n", radius);
    }

    @Override
    public double getSize() { return radius; }
}

class Document implements Drawable, Saveable {
    private String title;
    private String content;

    public Document(String title, String content) {
        this.title = title;
        this.content = content;
    }

    @Override
    public void draw() {
        System.out.println("Rendering document: " + title);
        System.out.println("  Content preview: " + content.substring(0, Math.min(40, content.length())) + "...");
    }

    @Override
    public void save(String filename) {
        System.out.println("Saving '" + title + "' to " + filename);
    }

    @Override
    public void load(String filename) {
        System.out.println("Loading document from " + filename);
    }
}

// ============================================================
// MAIN CLASS
// ============================================================
public class InterfaceDemo {

    public static void main(String[] args) {
        System.out.println("=== INTERFACE DEMONSTRATION ===\n");

        DrawableCircle circle = new DrawableCircle("Blue", 5.0);
        circle.draw();
        circle.showBorder(); // Default method from Drawable
        circle.resize(1.5);
        System.out.println("Circle size after resize: " + circle.getSize());

        System.out.println();

        Document doc = new Document("OOP Week 8 Notes",
                "Abstract classes enforce partial implementation; interfaces enforce pure contracts.");
        doc.draw();
        doc.showBorder(); // Default method from Drawable
        doc.save("week8_notes.pdf");
        doc.load("week8_notes.pdf");

        System.out.println("\nSaveable supported formats: " + Saveable.getSupportedFormats());

        // Polymorphism through interface reference
        System.out.println("\n=== INTERFACE REFERENCE POLYMORPHISM ===");
        Drawable[] drawables = { circle, doc };
        for (Drawable d : drawables) {
            d.draw(); // Dispatches to correct implementation at runtime
        }
    }
}
