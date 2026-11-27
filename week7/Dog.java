/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 7)
 * Date: November 26, 2026
 *
 * Class: Dog.java
 * Description: Subclass of Animal. Adds the breed field and fetch() behaviour,
 *              and overrides makeSound() and displayInfo() using super.
 */
public class Dog extends Animal {

    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age, "Woof!");  // Call the Animal constructor
        this.breed = breed;
    }

    public String getBreed() { return breed; }

    /** Override: Dogs fetch — this is dog-specific behaviour. */
    @Override
    public void makeSound() {
        System.out.println(name + " barks: Woof! Woof!");
    }

    /** Override: extend the parent's displayInfo() with breed information. */
    @Override
    public void displayInfo() {
        super.displayInfo();  // Print inherited name/age
        System.out.println("Species: Dog | Breed: " + breed);
    }

    /** Dog-specific method not in Animal. */
    public void fetch() {
        System.out.println(name + " is fetching the ball!");
    }
}
