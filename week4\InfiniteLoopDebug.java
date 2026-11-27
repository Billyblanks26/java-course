/**
 * Practical Session 4 - Task 6 (Step 6.1): Infinite Loop Analysis
 * Documents the three infinite loop bugs from the lab exercise and explains each root cause.
 * Note: The infinite loops are left commented so running this file does not hang the terminal.
 * @author Bill Waweru
 * @regNo 26ZAD201366
 * @date 2026-11-26
 */
public class InfiniteLoopDebug {
    public static void main(String[] args) {
        System.out.println("=== BUG 1: Missing Increment ===");
        System.out.println("int x = 1; while (x <= 5) { System.out.println(\"x = \" + x); }");
        System.out.println("Cause: x is never incremented, so x <= 5 remains true forever.");

        System.out.println("\n=== BUG 2: Wrong Direction ===");
        System.out.println("for (int i = 5; i >= 1; i++) { System.out.println(\"i = \" + i); }");
        System.out.println("Cause: i starts at 5 and increments (i++), moving away from termination (i < 1).");

        System.out.println("\n=== BUG 3: Missing Decrement ===");
        System.out.println("int y = 10; while (y > 0) { System.out.println(\"y = \" + y); }");
        System.out.println("Cause: y is never decremented, so y > 0 remains true forever.");
    }
}
