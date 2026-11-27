/**
 * Demonstrates the procedural programming approach to calculating
 * the area and perimeter of a rectangle using static methods and
 * separate local variables.
 *
 * @author Bill Waweru
 * @date 2026-11-26
 */
public class RectangleProcedural {

    /**
     * Calculates the area of a rectangle given its length and width.
     *
     * @param length the length of the rectangle
     * @param width  the width of the rectangle
     * @return the calculated area (length * width)
     */
    public static double calculateArea(double length, double width) {
        // Multiply length and width, then return the result
        return length * width;
    }

    /**
     * Calculates the perimeter of a rectangle given its length and width.
     *
     * @param length the length of the rectangle
     * @param width  the width of the rectangle
     * @return the calculated perimeter (2 * (length + width))
     */
    public static double calculatePerimeter(double length, double width) {
        // Formula: 2 * (length + width)
        return 2 * (length + width);
    }

    /**
     * Entry point of the program. Tests area and perimeter methods
     * with length = 5.0 and width = 3.0.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        // Data stored separately from the methods that operate on it
        double length = 5.0;
        double width = 3.0;

        // Pass data explicitly into static helper methods
        double area = calculateArea(length, width);
        double perimeter = calculatePerimeter(length, width);

        // Print the results
        System.out.println("Procedural Approach:");
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
    }
}
