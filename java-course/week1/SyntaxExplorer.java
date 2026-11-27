// Author: Bill Waweru | Date: 2026-11-26
// This is a single-line comment. It starts with two forward slashes.

/*
 * This is a multi-line comment.
 * It starts with slash-star and ends with star-slash.
 * Program: SyntaxExplorer - explores basic Java syntax elements and data types.
 */

// The class declaration (public class name must match SyntaxExplorer.java)
public class SyntaxExplorer {

    // The main method - entry point of the Java program
    public static void main(String[] args) {

        // Variable declaration and initialization
        // int is a data type for whole numbers
        // age is the variable name
        // 20 is the value assigned to age
        int age = 20;

        // double is a data type for decimal numbers
        double height = 1.75;

        // char is a data type for a single character
        char grade = 'A';

        // boolean is a data type for true/false values
        boolean isStudent = true;

        // String is a reference type for text
        String name = "Alice";

        // Print all variables with labels
        // The + operator concatenates each label string with its variable value
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
        System.out.println("Grade: " + grade);
        System.out.println("Is Student: " + isStudent);
    }
}
