/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 2)
 * Date: November 26, 2026
 *
 * Program: TypeConversion.java
 * Description: Demonstrates implicit widening casting, explicit narrowing
 *              casting, type mismatch error explanations, and String
 *              conversions in Java.
 */
public class TypeConversion {

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("         JAVA TYPE CONVERSION DEMONSTRATION");
        System.out.println("====================================================");

        // ============================================================
        // 1. IMPLICIT WIDENING CASTING (Automatic, safe conversion)
        // Order: byte -> short -> int -> long -> float -> double
        // ============================================================
        System.out.println("\n--- 1. Implicit Widening Casting ---");
        int intValue = 100;
        double intToDouble = intValue;      // int (32-bit) -> double (64-bit)
        long intToLong = intValue;          // int (32-bit) -> long (64-bit)

        float floatValue = 25.5f;
        double floatToDouble = floatValue;  // float (32-bit) -> double (64-bit)

        System.out.println("int to double (" + intValue + ")          : " + intToDouble);
        System.out.println("int to long (" + intValue + ")            : " + intToLong);
        System.out.println("float to double (" + floatValue + "f)     : " + floatToDouble);

        // ============================================================
        // 2. EXPLICIT NARROWING CASTING (Manual cast, potential precision loss)
        // ============================================================
        System.out.println("\n--- 2. Explicit Narrowing Casting ---");
        double pi = 3.14159;
        int truncatedPi = (int) pi;         // Fractional part .14159 is truncated

        double largeDouble = 123.456789;
        float narrowedFloat = (float) largeDouble; // Precision reduced to ~7 digits

        System.out.println("Original double (pi)         : " + pi);
        System.out.println("Cast double -> int           : " + truncatedPi + " (decimal truncated)");
        System.out.println("Original largeDouble         : " + largeDouble);
        System.out.println("Cast double -> float         : " + narrowedFloat + " (precision reduced)");

        // ============================================================
        // 3. TYPE MISMATCH ERROR EXAMPLES (Commented out so code compiles)
        // ============================================================
        System.out.println("\n--- 3. Common Type Mismatch Errors (Explained) ---");

        // Error Example A: Assigning double literal to int without explicit cast
        // int wholeNum = 3.14; // COMPILER ERROR: incompatible types: possible lossy conversion from double to int
        System.out.println("Example A: `int wholeNum = 3.14;` fails because Java will not implicitly truncate a double.");

        // Error Example B: Assigning String literal directly to int
        // int parsed = "123"; // COMPILER ERROR: incompatible types: String cannot be converted to int
        System.out.println("Example B: `int parsed = \"123\";` fails because String is an object, not a numeric primitive.");

        // Error Example C: Assigning decimal literal without 'f' suffix to float
        // float rate = 7.5; // COMPILER ERROR: incompatible types: possible lossy conversion from double to float
        System.out.println("Example C: `float rate = 7.5;` fails because 7.5 is a double by default; use 7.5f.");

        // Error Example D: Assigning out-of-range integer literal to long without 'L' suffix
        // long bigNum = 8000000000; // COMPILER ERROR: integer number too large
        System.out.println("Example D: `long bigNum = 8000000000;` fails because the literal exceeds int max without 'L'.");

        // ============================================================
        // 4. STRING CONVERSIONS
        // ============================================================
        System.out.println("\n--- 4. String Conversions ---");
        // Number to String using concatenation
        String numAsString = "" + 42;
        // String to int using Integer.parseInt()
        int parsedInt = Integer.parseInt("123");
        // String to double using Double.parseDouble()
        double parsedDouble = Double.parseDouble("45.67");

        System.out.println("int 42 to String (\"\" + 42)   : \"" + numAsString + "\" (length: " + numAsString.length() + ")");
        System.out.println("String \"123\" to int          : " + parsedInt + " (parsedInt + 7 = " + (parsedInt + 7) + ")");
        System.out.println("String \"45.67\" to double     : " + parsedDouble + " (parsedDouble * 2 = " + (parsedDouble * 2) + ")");

        System.out.println("\n====================================================");
    }
}
