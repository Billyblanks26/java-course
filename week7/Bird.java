/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 7)
 * Date: November 26, 2026
 *
 * Class: Bird.java
 * Description: Subclass of Animal. Adds canFly field and fly() behaviour,
 *              and overrides makeSound() and displayInfo().
 */
public class Bird extends Animal {

    private boolean canFly;
    private double wingspan; // in centimetres

    public Bird(String name, int age, boolean canFly, double wingspan) {
        super(name, age, "Tweet!");
        this.canFly = canFly;
        this.wingspan = wingspan;
    }

    public boolean canFly()       { return canFly; }
    public double getWingspan()   { return wingspan; }

    @Override
    public void makeSound() {
        System.out.println(name + " chirps: Tweet! Tweet!");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Species: Bird | Can Fly: " + canFly
                + " | Wingspan: " + wingspan + " cm");
    }

    /** Bird-specific method. */
    public void fly() {
        if (canFly) {
            System.out.println(name + " is soaring through the sky!");
        } else {
            System.out.println(name + " cannot fly.");
        }
    }
}
