/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 8)
 * Date: November 26, 2026
 *
 * Program: InterfaceDeepDive.java
 * Description: Explores advanced interface features:
 *   - Interface inheritance (one interface extending another)
 *   - Default method resolution
 *   - Static interface methods
 *   - Implementing multiple interfaces
 *   - Functional interface concept
 */

// ============================================================
// INTERFACE INHERITANCE
// ============================================================
interface Printable {
    void print();
    default String getFormat() { return "Generic Format"; }
}

interface AdvancedPrintable extends Printable {
    void printWithHeader(String header);    // Extends Printable with extra method
    @Override
    default String getFormat() { return "Advanced Format"; } // Overrides default
}

// ============================================================
// MULTIPLE INTERFACE IMPLEMENTATION
// ============================================================
interface Serializable {
    String serialize();
    static String getSerializationVersion() { return "v2.1"; }
}

interface Comparable2 {
    int compareTo2(Object other);
}

class Report implements AdvancedPrintable, Serializable, Comparable2 {

    private String title;
    private int pageCount;

    public Report(String title, int pageCount) {
        this.title = title;
        this.pageCount = pageCount;
    }

    @Override
    public void print() {
        System.out.println("Printing report: " + title + " (" + pageCount + " pages)");
    }

    @Override
    public void printWithHeader(String header) {
        System.out.println("=== " + header + " ===");
        print();
    }

    @Override
    public String serialize() {
        return "{\"title\":\"" + title + "\",\"pages\":" + pageCount + "}";
    }

    @Override
    public int compareTo2(Object other) {
        if (other instanceof Report) {
            return Integer.compare(this.pageCount, ((Report) other).pageCount);
        }
        return 0;
    }
}

// ============================================================
// FUNCTIONAL INTERFACE (single abstract method — lambda-ready)
// ============================================================
@FunctionalInterface
interface Validator {
    boolean validate(String input);
}

// ============================================================
// MAIN CLASS
// ============================================================
public class InterfaceDeepDive {

    public static void main(String[] args) {
        System.out.println("=== INTERFACE DEEP DIVE ===\n");

        Report r1 = new Report("Annual Financial Report", 85);
        Report r2 = new Report("Weekly Summary", 12);

        // Interface methods
        r1.print();
        r1.printWithHeader("UNIVERSITY PRESS");
        System.out.println("Format: " + r1.getFormat()); // AdvancedPrintable default

        System.out.println("\nSerialized r1: " + r1.serialize());
        System.out.println("Serialization version: " + Serializable.getSerializationVersion());

        int cmp = r1.compareTo2(r2);
        System.out.println("r1 vs r2 (by page count): " + (cmp > 0 ? "r1 is longer" : "r2 is longer or equal"));

        // Interface reference polymorphism
        System.out.println("\n=== INTERFACE REFERENCE POLYMORPHISM ===");
        Printable p = r1;        // Report viewed as Printable
        p.print();
        Serializable s = r1;     // Report viewed as Serializable
        System.out.println(s.serialize());

        // Functional interface with lambda
        System.out.println("\n=== FUNCTIONAL INTERFACE (Lambda) ===");
        Validator notEmpty = input -> !input.trim().isEmpty();
        Validator isEmail  = input -> input.contains("@") && input.contains(".");

        String[] testInputs = { "bill@example.com", "", "  ", "notanemail" };
        for (String input : testInputs) {
            System.out.printf("'%-20s' | Not empty: %-5s | Valid email: %s%n",
                    input, notEmpty.validate(input), isEmail.validate(input));
        }
    }
}
