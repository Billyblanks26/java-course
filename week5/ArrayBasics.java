/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 5)
 * Date: November 26, 2026
 *
 * Program: ArrayBasics.java
 * Description: Demonstrates array declaration, initialization, element access,
 *              length property, traditional and enhanced for-loops, and default values.
 */
public class ArrayBasics {

    public static void main(String[] args) {
        // ============================================================
        // SECTION 1: DECLARING AND INITIALIZING ARRAYS
        // ============================================================
        // Method 1: Declare array with size, then assign values individually.
        int[] numbers = new int[5];
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;

        // Method 2: Declare and initialize in one line using curly braces.
        int[] scores = {85, 92, 78, 95, 88, 76, 90};

        // Method 3: Declare a String array.
        String[] names = {"Alice", "Bob", "Charlie", "Diana"};

        // ============================================================
        // SECTION 2: ACCESSING ARRAY ELEMENTS
        // ============================================================
        System.out.println("=== ACCESSING ARRAY ELEMENTS ===");
        System.out.println("First number: " + numbers[0]); // 10
        System.out.println("Third number: " + numbers[2]); // 30
        System.out.println("Last number: " + numbers[4]);  // 50

        System.out.println("Length of numbers array: " + numbers.length);
        System.out.println("Length of scores array: " + scores.length);
        System.out.println("Length of names array: " + names.length);

        // ============================================================
        // SECTION 3: ITERATING WITH A TRADITIONAL FOR LOOP
        // ============================================================
        System.out.println("\n=== TRADITIONAL FOR LOOP ===");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }

        // ============================================================
        // SECTION 4: ITERATING WITH AN ENHANCED FOR LOOP
        // ============================================================
        System.out.println("\n=== ENHANCED FOR LOOP ===");
        for (int num : numbers) {
            System.out.println("Value: " + num);
        }

        System.out.println("\n=== NAMES ARRAY ===");
        for (String name : names) {
            System.out.println("Name: " + name);
        }

        // ============================================================
        // SECTION 5: DEFAULT VALUES
        // ============================================================
        System.out.println("\n=== DEFAULT VALUES ===");
        int[] defaultInts = new int[3];
        System.out.println("Default int: " + defaultInts[0]); // 0

        boolean[] defaultBooleans = new boolean[3];
        System.out.println("Default boolean: " + defaultBooleans[0]); // false

        String[] defaultStrings = new String[3];
        System.out.println("Default String: " + defaultStrings[0]); // null
    }
}
