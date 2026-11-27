/**
 * Practical Session 4 - Task 6 (Step 6.3): Fixed Loops
 * Corrected implementations of all three loops so each terminates properly.
 * @author Bill Waweru
 * @regNo 26ZAD201366
 * @date 2026-11-26
 */
public class FixedLoops {
    public static void main(String[] args) {
        // FIXED BUG 1: Print numbers 1 to 5
        System.out.println("=== FIXED BUG 1 ===");
        int x = 1;
        while (x <= 5) {
            System.out.println("x = " + x);
            x++;
        }

        // FIXED BUG 2: Countdown from 5 to 1
        System.out.println("\n=== FIXED BUG 2 ===");
        for (int i = 5; i >= 1; i--) {
            System.out.println("i = " + i);
        }

        // FIXED BUG 3: Countdown from 10 to 1
        System.out.println("\n=== FIXED BUG 3 ===");
        int y = 10;
        while (y > 0) {
            System.out.println("y = " + y);
            y--;
        }

        System.out.println("\nAll loops terminated successfully!");
    }
}
