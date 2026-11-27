/**
 * My first Java program for Object-Oriented Programming (Week 1).
 * Demonstrates basic class structure, the main entry point, and console output.
 *
 * @author Bill Waweru
 * @date 2026-11-26
 */
// public: access modifier making this class accessible from anywhere.
// class: keyword used to declare a class.
// HelloWorld: class name, which must match the filename HelloWorld.java.
public class HelloWorld {

    // public: accessible from anywhere so the JVM can invoke it.
    // static: belongs to the class itself rather than an instance of the class.
    // void: this method does not return any value.
    // main: the entry point of any standalone Java application.
    // String[] args: array of String arguments passed from the command line.
    public static void main(String[] args) {
        // System.out.println prints a line of text followed by a newline to the console.
        // Text enclosed in double quotes is a String literal.
        System.out.println("Hello, World!");

        // Print student name
        System.out.println("My name is: Bill Waweru");

        // Print registration number
        System.out.println("Registration Number: 26ZAD201366");

        // Print university placeholder
        System.out.println("I am learning Java at [Your University]");

        // Print submission date
        System.out.println("Today's date is: 2026-11-26");
    }
}
