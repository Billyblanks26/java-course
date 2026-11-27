import java.util.Scanner;

/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 5)
 * Date: November 26, 2026
 *
 * Problem 4: Supermarket Barcode Checker (Mombasa)
 * Description: Validates a 13-digit EAN-13 barcode by extracting digits via
 *              charAt(), computing the weighted check digit, and comparing it
 *              with the 13th digit.
 */
public class Problem04_SupermarketBarcodeChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== MOMBASA SUPERMARKET BARCODE CHECKER ===");
        System.out.print("Enter a 13-digit barcode: ");
        String barcode = scanner.nextLine().trim();

        // Validate length
        if (barcode.length() != 13) {
            System.out.println("Invalid Barcode (must be exactly 13 digits).");
            scanner.close();
            return;
        }

        // Validate that every character is a digit
        for (int i = 0; i < barcode.length(); i++) {
            if (!Character.isDigit(barcode.charAt(i))) {
                System.out.println("Invalid Barcode (contains non-digit character '" + barcode.charAt(i) + "').");
                scanner.close();
                return;
            }
        }

        int sumOdd = 0;  // 1st, 3rd, 5th, 7th, 9th, 11th -> indices 0, 2, 4, 6, 8, 10
        int sumEven = 0; // 2nd, 4th, 6th, 8th, 10th, 12th -> indices 1, 3, 5, 7, 9, 11

        for (int i = 0; i < 12; i++) {
            int digit = barcode.charAt(i) - '0';
            if ((i + 1) % 2 != 0) {
                sumOdd += digit;
            } else {
                sumEven += digit;
            }
        }

        int checkDigit = (10 - ((sumOdd + 3 * sumEven) % 10)) % 10;
        int actualLastDigit = barcode.charAt(12) - '0';

        System.out.println("Sum of odd positions  : " + sumOdd);
        System.out.println("Sum of even positions : " + sumEven);
        System.out.println("Computed check digit  : " + checkDigit);
        System.out.println("Actual 13th digit     : " + actualLastDigit);

        if (checkDigit == actualLastDigit) {
            System.out.println("Valid Barcode");
        } else {
            System.out.println("Invalid Barcode");
        }

        scanner.close();
    }
}
