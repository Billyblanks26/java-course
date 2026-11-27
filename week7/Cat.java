/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 7)
 * Date: November 26, 2026
 *
 * Class: Cat.java
 * Description: Subclass of Animal. Adds the indoor field and purr() behaviour,
 *              and overrides makeSound() and displayInfo().
 */
public class Cat extends Animal {

    private boolean isIndoor;

    public Cat(String name, int age, boolean isIndoor) {
        super(name, age, "Meow!");
        this.isIndoor = isIndoor;
    }

    public boolean isIndoor() { return isIndoor; }

    @Override
    public void makeSound() {
        System.out.println(name + " meows: Meow! Meow!");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Species: Cat | Indoor: " + isIndoor);
    }

    /** Cat-specific method. */
    public void purr() {
        System.out.println(name + " is purring contentedly...");
    }
}
