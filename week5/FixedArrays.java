/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 5)
 * Date: November 26, 2026
 *
 * Program: FixedArrays.java
 * Description: Contains the corrected versions of all three array index bugs
 *              from ArrayIndexDebug.java.
 */
public class FixedArrays {

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        // ============================================================
        // FIXED BUG 1: Print all elements safely (i < numbers.length)
        // ============================================================
        System.out.println("=== FIXED BUG 1 ===");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }

        // ============================================================
        // FIXED BUG 2: Access last element using numbers.length - 1
        // ============================================================
        System.out.println("\n=== FIXED BUG 2 ===");
        System.out.println("Last element: " + numbers[numbers.length - 1]);

        // ============================================================
        // FIXED BUG 3: Access first element using index 0
        // ============================================================
        System.out.println("\n=== FIXED BUG 3 ===");
        System.out.println("First element: " + numbers[0]);

        System.out.println("\nAll arrays accessed safely!");
    }
}
