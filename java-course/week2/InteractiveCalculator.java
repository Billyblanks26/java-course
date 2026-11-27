import java.util.Scanner;

/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 2)
 * Date: November 26, 2026
 *
 * Program: InteractiveCalculator.java
 * Description: Reads the user's name and two numbers via Scanner, performs
 *              arithmetic operations (including division and integer modulus
 *              with zero guards), computes the average and square of num1,
 *              displays formatted results, and closes the Scanner.
 */
public class InteractiveCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("====================================================");
        System.out.println("            INTERACTIVE JAVA CALCULATOR");
        System.out.println("====================================================");

        // Read user's name first using nextLine()
        System.out.print("Enter your name: ");
        String userName = scanner.nextLine();

        // Read two numeric inputs using nextDouble()
        System.out.print("Enter the first number (num1): ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter the second number (num2): ");
        double num2 = scanner.nextDouble();

        // Perform core calculations
        double sum = num1 + num2;
        double difference = num1 - num2;
        double product = num1 * num2;
        double average = (num1 + num2) / 2.0;
        double squareNum1 = num1 * num1;

        // Display formatted calculation summary
        System.out.println("\n----------------------------------------------------");
        System.out.println("Hello, " + userName + "! Here are your results:");
        System.out.println("----------------------------------------------------");
        System.out.printf("Inputs               : num1 = %.2f, num2 = %.2f%n", num1, num2);
        System.out.printf("Addition             : %.2f + %.2f = %.2f%n", num1, num2, sum);
        System.out.printf("Subtraction          : %.2f - %.2f = %.2f%n", num1, num2, difference);
        System.out.printf("Multiplication       : %.2f * %.2f = %.2f%n", num1, num2, product);

        // Guard against division by zero
        if (num2 != 0) {
            double quotient = num1 / num2;
            System.out.printf("Division             : %.2f / %.2f = %.4f%n", num1, num2, quotient);
        } else {
            System.out.println("Division             : Undefined (cannot divide by zero)");
        }

        // Guard against integer modulus by zero
        int intNum1 = (int) num1;
        int intNum2 = (int) num2;
        if (intNum2 != 0) {
            int modulus = intNum1 % intNum2;
            System.out.printf("Integer Modulus      : %d %% %d = %d%n", intNum1, intNum2, modulus);
        } else {
            System.out.println("Integer Modulus      : Undefined (integer divisor (int) num2 is zero)");
        }

        System.out.printf("Average              : %.2f%n", average);
        System.out.printf("Square of num1       : %.2f^2 = %.2f%n", num1, squareNum1);
        System.out.println("====================================================");

        // Close the Scanner to release the underlying input stream resource
        scanner.close();
    }
}
