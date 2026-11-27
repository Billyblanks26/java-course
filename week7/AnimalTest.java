/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 7)
 * Date: November 26, 2026
 *
 * Program: AnimalTest.java
 * Description: Tests all three subclasses (Dog, Cat, Bird), demonstrates
 *              runtime polymorphism via an Animal[] array, instanceof checks,
 *              and verifies super method calls within overrides.
 */
public class AnimalTest {

    public static void main(String[] args) {
        // ============================================================
        // 1. DIRECT SUBCLASS TESTING
        // ============================================================
        System.out.println("====================================================");
        System.out.println("             ANIMAL DIRECT TESTS");
        System.out.println("====================================================");

        Dog dog = new Dog("Max", 3, "Labrador");
        dog.displayInfo();
        dog.makeSound();
        dog.eat();      // Inherited from Animal
        dog.fetch();    // Dog-specific
        System.out.println();

        Cat cat = new Cat("Whiskers", 5, true);
        cat.displayInfo();
        cat.makeSound();
        cat.sleep();    // Inherited from Animal
        cat.purr();     // Cat-specific
        System.out.println();

        Bird bird = new Bird("Tweety", 2, true, 25.5);
        bird.displayInfo();
        bird.makeSound();
        bird.fly();     // Bird-specific
        System.out.println();

        // ============================================================
        // 2. RUNTIME POLYMORPHISM via Animal array
        // ============================================================
        System.out.println("====================================================");
        System.out.println("         POLYMORPHISM — Animal[] ARRAY");
        System.out.println("====================================================");

        // All three subclass objects are stored as Animal references
        Animal[] animals = {
            new Dog("Buddy", 2, "Poodle"),
            new Cat("Luna", 4, false),
            new Bird("Kiwi", 1, false, 15.0)
        };

        for (Animal animal : animals) {
            animal.displayInfo();   // Calls overridden version at runtime
            animal.makeSound();     // Calls overridden version at runtime

            // Downcasting after instanceof check for subclass-specific methods
            if (animal instanceof Dog) {
                ((Dog) animal).fetch();
            } else if (animal instanceof Cat) {
                ((Cat) animal).purr();
            } else if (animal instanceof Bird) {
                ((Bird) animal).fly();
            }
            System.out.println();
        }
    }
}
