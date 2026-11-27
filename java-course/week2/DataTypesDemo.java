/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 2)
 * Date: November 26, 2026
 *
 * Program: DataTypesDemo.java
 * Description: Demonstrates all 8 primitive data types in Java
 *              (byte, short, int, long, float, double, char, boolean)
 *              and the String reference type, organized under clear headers.
 */
public class DataTypesDemo {

    public static void main(String[] args) {
        // ============================================================
        // 1. INTEGER PRIMITIVE TYPES (Whole Numbers)
        // ============================================================
        // byte: 8-bit signed integer (-128 to 127)
        byte studentAge = 20;

        // short: 16-bit signed integer (-32,768 to 32,767)
        short yearOfBirth = 2006;

        // int: 32-bit signed integer (-2,147,483,648 to 2,147,483,647)
        int population = 54000000;

        // long: 64-bit signed integer; requires 'L' suffix for literals exceeding int range
        long worldPopulation = 8000000000L;

        // ============================================================
        // 2. FLOATING-POINT PRIMITIVE TYPES (Decimal Numbers)
        // ============================================================
        // float: 32-bit single-precision; requires 'f' suffix
        float interestRate = 7.5f;

        // double: 64-bit double-precision (default for decimal literals in Java)
        double accountBalance = 15000.75;

        // ============================================================
        // 3. CHARACTER PRIMITIVE TYPE (Single 16-bit Unicode Character)
        // ============================================================
        char grade = 'A';
        char currencySymbol = 'K';

        // ============================================================
        // 4. BOOLEAN PRIMITIVE TYPE (Logical true/false)
        // ============================================================
        boolean isActive = true;
        boolean isVerified = false;

        // ============================================================
        // 5. REFERENCE TYPE (String - Sequence of Characters)
        // ============================================================
        String studentName = "Bill Waweru";
        String courseName = "Object-Oriented Programming";

        // ============================================================
        // DISPLAY ALL VARIABLES UNDER CLEAR SECTION HEADERS
        // ============================================================
        System.out.println("====================================================");
        System.out.println("         JAVA DATA TYPES DEMONSTRATION");
        System.out.println("====================================================");

        System.out.println("\n--- 1. Integer Types ---");
        System.out.println("Student Age (byte)           : " + studentAge);
        System.out.println("Year of Birth (short)        : " + yearOfBirth);
        System.out.println("Country Population (int)     : " + population);
        System.out.println("World Population (long)      : " + worldPopulation);

        System.out.println("\n--- 2. Floating-Point Types ---");
        System.out.println("Interest Rate (float)        : " + interestRate + "%");
        System.out.println("Account Balance (double)     : " + currencySymbol + accountBalance);

        System.out.println("\n--- 3. Character Type ---");
        System.out.println("Course Grade (char)          : " + grade);
        System.out.println("Currency Symbol (char)       : " + currencySymbol);

        System.out.println("\n--- 4. Boolean Type ---");
        System.out.println("Account Active (boolean)     : " + isActive);
        System.out.println("Email Verified (boolean)     : " + isVerified);

        System.out.println("\n--- 5. Reference Type (String) ---");
        System.out.println("Student Name (String)        : " + studentName);
        System.out.println("Course Name (String)         : " + courseName);

        System.out.println("\n====================================================");
    }
}
