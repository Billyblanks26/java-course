/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 2)
 * Date: November 26, 2026
 *
 * Program: OperatorsDemo.java
 * Description: Demonstrates arithmetic operators, operator precedence,
 *              relational operators, logical operators, and
 *              increment/decrement operators in Java.
 */
public class OperatorsDemo {

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("           JAVA OPERATORS DEMONSTRATION");
        System.out.println("====================================================");

        // ============================================================
        // 1. ARITHMETIC OPERATORS
        // ============================================================
        int a = 17;
        int b = 5;

        System.out.println("\n--- 1. Arithmetic Operators (a = " + a + ", b = " + b + ") ---");
        System.out.println("Addition (a + b)             : " + (a + b));
        System.out.println("Subtraction (a - b)          : " + (a - b));
        System.out.println("Multiplication (a * b)       : " + (a * b));
        System.out.println("Integer Division (a / b)     : " + (a / b)); // Truncates decimal part
        System.out.println("Modulus / Remainder (a % b)  : " + (a % b)); // Remainder after division

        // ============================================================
        // 2. OPERATOR PRECEDENCE
        // ============================================================
        System.out.println("\n--- 2. Operator Precedence ---");
        int expr1 = 10 + 5 * 2;          // Multiplication runs before addition: 10 + 10 = 20
        int expr2 = (10 + 5) * 2;        // Parentheses force addition first: 15 * 2 = 30
        int expr3 = 20 % 3 + 4 * 2;      // % and * run left-to-right before +: 2 + 8 = 10

        System.out.println("10 + 5 * 2                   = " + expr1);
        System.out.println("(10 + 5) * 2                 = " + expr2);
        System.out.println("20 % 3 + 4 * 2               = " + expr3);

        // ============================================================
        // 3. RELATIONAL OPERATORS (Return boolean true/false)
        // ============================================================
        System.out.println("\n--- 3. Relational Operators (a = " + a + ", b = " + b + ") ---");
        System.out.println("a == b (Equal to)            : " + (a == b));
        System.out.println("a != b (Not equal to)        : " + (a != b));
        System.out.println("a > b  (Greater than)        : " + (a > b));
        System.out.println("a < b  (Less than)           : " + (a < b));
        System.out.println("a >= b (Greater or equal)    : " + (a >= b));
        System.out.println("a <= b (Less or equal)       : " + (a <= b));

        // ============================================================
        // 4. LOGICAL OPERATORS
        // ============================================================
        boolean x = true;
        boolean y = false;

        System.out.println("\n--- 4. Logical Operators (x = " + x + ", y = " + y + ") ---");
        System.out.println("x && y (Logical AND)         : " + (x && y));
        System.out.println("x || y (Logical OR)          : " + (x || y));
        System.out.println("!x     (Logical NOT on x)    : " + (!x));
        System.out.println("!y     (Logical NOT on y)    : " + (!y));

        // ============================================================
        // 5. INCREMENT AND DECREMENT OPERATORS
        // ============================================================
        int counter = 5;

        System.out.println("\n--- 5. Increment & Decrement Operators ---");
        System.out.println("Initial counter              : " + counter);
        // Post-increment: uses current value (5), then increments to 6
        System.out.println("Post-increment (counter++)   : " + (counter++));
        System.out.println("Value after counter++        : " + counter);
        // Pre-increment: increments first (6 -> 7), then uses new value (7)
        System.out.println("Pre-increment (++counter)    : " + (++counter));
        System.out.println("Value after ++counter        : " + counter);
        // Post-decrement and pre-decrement for completeness
        System.out.println("Post-decrement (counter--)   : " + (counter--));
        System.out.println("Value after counter--        : " + counter);
        System.out.println("Pre-decrement (--counter)    : " + (--counter));

        System.out.println("\n====================================================");
    }
}
