/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 6)
 * Date: November 26, 2026
 *
 * Class: Book.java
 * Description: Represents a Book using strict encapsulation: private fields,
 *              validated price setter, getters, and borrow/return behaviors.
 */
public class Book {

    // 1. PRIVATE FIELDS (Attributes)
    private String title;
    private String author;
    private double price;
    private boolean isAvailable;

    // 2. CONSTRUCTOR
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        setPrice(price);        // Enforce non-negative price via setter
        this.isAvailable = true; // New books are available by default
    }

    // 3. GETTERS (Accessors)
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // 4. SETTERS (Mutators)
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Error: Price cannot be negative.");
        }
    }

    // 5. BEHAVIORAL METHODS
    public void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("You have borrowed: " + title);
        } else {
            System.out.println("Sorry, " + title + " is currently out of stock.");
        }
    }

    public void returnBook() {
        isAvailable = true;
        System.out.println("You have returned: " + title);
    }

    public void displayBookInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.printf("Price: KSh %.2f%n", price);
        System.out.println("Status: " + (isAvailable ? "Available" : "Borrowed"));
        System.out.println("-------------------------");
    }
}
