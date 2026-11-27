/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 5)
 * Date: November 26, 2026
 *
 * Program: ArrayIndexDebug.java
 * Description: Intentionally contains three common ArrayIndexOutOfBoundsException
 *              bugs from Task 6 for debugging analysis. See FixedArrays.java
 *              for the corrected implementation.
 */
public class ArrayIndexDebug {

    public static void main(String[] args) {
        // Declare an array of 5 elements (valid indices: 0, 1, 2, 3, 4).
        int[] numbers = {10, 20, 30, 40, 50};

        // ============================================================
        // BUG 1: Off-by-one error in loop condition
        // ============================================================
        System.out.println("=== BUG 1 ===");
        // BUG: i <= numbers.length allows i to reach 5, which is out of bounds.
        // FIX: Change <= to <.
        for (int i = 0; i <= numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }

        // ============================================================
        // BUG 2: Accessing invalid index directly
        // ============================================================
        System.out.println("\n=== BUG 2 ===");
        // BUG: numbers[5] is out of bounds for a length-5 array.
        // FIX: Use numbers[numbers.length - 1].
        System.out.println("Last element: " + numbers[5]);

        // ============================================================
        // BUG 3: Negative index
        // ============================================================
        System.out.println("\n=== BUG 3 ===");
        // BUG: Index -1 is invalid; arrays start at index 0.
        // FIX: Use numbers[0].
        System.out.println("First element: " + numbers[-1]);
    }
}
