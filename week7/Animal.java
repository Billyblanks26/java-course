/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 7)
 * Date: November 26, 2026
 *
 * Class: Animal.java
 * Description: Base (parent/superclass) that all animals inherit from.
 *              Demonstrates basic inheritance: shared fields and methods that
 *              subclasses inherit without rewriting, and the makeSound() method
 *              that subclasses override.
 */
public class Animal {

    // Protected fields: accessible to subclasses and to same-package classes
    protected String name;
    protected int age;
    protected String sound;

    // Constructor
    public Animal(String name, int age, String sound) {
        this.name = name;
        this.age = age;
        this.sound = sound;
    }

    // ---- Getters ----
    public String getName() { return name; }
    public int getAge()     { return age; }
    public String getSound(){ return sound; }

    // ---- Shared Methods (inherited by all subclasses) ----

    /** Displays the animal's basic information. */
    public void displayInfo() {
        System.out.println("Name: " + name + " | Age: " + age + " year(s)");
    }

    /** Makes a sound. Subclasses override this to provide specific behavior. */
    public void makeSound() {
        System.out.println(name + " says: " + sound);
    }

    /** All animals eat; this behaviour is the same for all unless overridden. */
    public void eat() {
        System.out.println(name + " is eating.");
    }

    /** All animals sleep. */
    public void sleep() {
        System.out.println(name + " is sleeping.");
    }
}
