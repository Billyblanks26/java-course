/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 6)
 * Date: November 26, 2026
 *
 * Program: EncapsulationDemo.java
 * Description: Compares a poorly designed class with public fields (BadStudent)
 *              against a well-encapsulated class with private fields and
 *              validating setters (GoodStudent).
 */

// ============================================================
// POORLY DESIGNED CLASS (Violates Encapsulation)
// ============================================================
class BadStudent {
    public String name;
    public int age;
    public double gpa;
}

// ============================================================
// WELL-DESIGNED CLASS (Follows Encapsulation)
// ============================================================
class GoodStudent {
    private String name;
    private int age;
    private double gpa;

    public GoodStudent(String name, int age, double gpa) {
        this.name = name;
        setAge(age); // Validate through setter
        setGpa(gpa); // Validate through setter
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0 && age <= 150) {
            this.age = age;
        } else {
            System.out.println("Error: Invalid age. Age must be between 0 and 150.");
        }
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Error: Invalid GPA. GPA must be between 0.0 and 4.0.");
        }
    }
}

// ============================================================
// MAIN CLASS
// ============================================================
public class EncapsulationDemo {

    public static void main(String[] args) {
        System.out.println("=== TESTING BAD STUDENT ===");
        BadStudent bad = new BadStudent();
        bad.name = "Alice";
        bad.age = -100; // Allowed without encapsulation
        bad.gpa = 15.5; // Allowed without encapsulation

        System.out.println("BadStudent Name: " + bad.name);
        System.out.println("BadStudent Age: " + bad.age + " (Corrupted!)");
        System.out.println("BadStudent GPA: " + bad.gpa + " (Corrupted!)");

        System.out.println("\n=== TESTING GOOD STUDENT ===");
        GoodStudent good = new GoodStudent("Bob", 20, 3.5);
        System.out.println("GoodStudent Name: " + good.getName());
        System.out.println("GoodStudent Age: " + good.getAge());
        System.out.println("GoodStudent GPA: " + good.getGpa());

        System.out.println("\nAttempting to set invalid age and GPA...");
        good.setAge(-100); // Rejected by validation
        good.setGpa(15.5); // Rejected by validation

        System.out.println("GoodStudent Age after invalid attempt: " + good.getAge());
        System.out.println("GoodStudent GPA after invalid attempt: " + good.getGpa());
    }
}
