/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 6)
 * Date: November 26, 2026
 *
 * Program: BookTest.java
 * Description: Tests encapsulation, price validation, and borrow/return
 *              behavior on the Book class.
 */
public class BookTest {

    public static void main(String[] args) {
        // Create a new Book object
        Book myBook = new Book("Java Programming", "John Doe", 1500.00);

        // Display initial info
        myBook.displayBookInfo();

        // Test invalid setter
        System.out.println("Attempting to change price to -500...");
        myBook.setPrice(-500); // Triggers validation error; price remains 1500.00

        // Test borrowing and returning
        System.out.println("\nBorrowing the book...");
        myBook.borrowBook();
        myBook.displayBookInfo();

        System.out.println("Returning the book...");
        myBook.returnBook();
        myBook.displayBookInfo();
    }
}
