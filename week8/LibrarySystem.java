/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 8)
 * Date: November 26, 2026
 *
 * Program: LibrarySystem.java
 * Description: Real-world integrated OOP system combining abstract classes,
 *              multiple interfaces, encapsulation, and inheritance for a
 *              Kenyan university library.
 *
 * Design:
 *   Abstract: LibraryItem (title, author, year, availability)
 *   Interfaces: Borrowable, Searchable, Catalogueable
 *   Concrete: PhysicalBook, EBook, Journal
 *   Manager: Library (ArrayList<LibraryItem>)
 */

import java.util.ArrayList;

// ============================================================
// INTERFACES
// ============================================================
interface Borrowable {
    boolean checkOut(String borrowerName);
    boolean returnItem();
    boolean isAvailable();
    int getMaxBorrowDays();
}

interface Searchable {
    boolean matchesKeyword(String keyword);
    String getSummary();
}

interface Catalogueable {
    String getCatalogueId();
    String getCategory();
}

// ============================================================
// ABSTRACT CLASS
// ============================================================
abstract class LibraryItem implements Borrowable, Searchable, Catalogueable {

    protected String title;
    protected String author;
    protected int yearPublished;
    protected boolean available;
    protected String currentBorrower;

    public LibraryItem(String title, String author, int yearPublished) {
        this.title = title;
        this.author = author;
        this.yearPublished = yearPublished;
        this.available = true;
        this.currentBorrower = null;
    }

    // Concrete shared methods
    @Override
    public boolean isAvailable() { return available; }

    @Override
    public boolean checkOut(String borrowerName) {
        if (!available) {
            System.out.println("[UNAVAILABLE] '" + title + "' is currently borrowed by " + currentBorrower + ".");
            return false;
        }
        available = false;
        currentBorrower = borrowerName;
        System.out.println("[CHECKED OUT] '" + title + "' checked out by " + borrowerName
                + " (max " + getMaxBorrowDays() + " days).");
        return true;
    }

    @Override
    public boolean returnItem() {
        if (available) {
            System.out.println("[INFO] '" + title + "' was not checked out.");
            return false;
        }
        available = true;
        currentBorrower = null;
        System.out.println("[RETURNED] '" + title + "' has been returned.");
        return true;
    }

    @Override
    public boolean matchesKeyword(String keyword) {
        String kw = keyword.toLowerCase();
        return title.toLowerCase().contains(kw) || author.toLowerCase().contains(kw);
    }

    public void displayStatus() {
        System.out.printf("[%s] %-35s | %-18s | %d | %s%n",
                getCatalogueId(), title, author, yearPublished,
                available ? "Available" : "Borrowed by " + currentBorrower);
    }

    // Abstract — each item type has its own catalogue ID format and borrowing rules
    @Override public abstract String getCatalogueId();
    @Override public abstract String getCategory();
    @Override public abstract int getMaxBorrowDays();
    @Override public abstract String getSummary();
}

// ============================================================
// CONCRETE SUBCLASSES
// ============================================================
class PhysicalBook extends LibraryItem {
    private String isbn;
    private int numberOfPages;

    public PhysicalBook(String title, String author, int year, String isbn, int pages) {
        super(title, author, year);
        this.isbn = isbn;
        this.numberOfPages = pages;
    }

    @Override public String getCatalogueId()  { return "BK-" + isbn.substring(isbn.length() - 4); }
    @Override public String getCategory()     { return "Physical Book"; }
    @Override public int    getMaxBorrowDays(){ return 14; }
    @Override public String getSummary() {
        return getCategory() + ": \"" + title + "\" by " + author + " (" + yearPublished + "), "
                + numberOfPages + " pages, ISBN: " + isbn;
    }
}

class EBook extends LibraryItem {
    private String fileFormat;
    private double fileSizeMB;

    public EBook(String title, String author, int year, String fileFormat, double fileSizeMB) {
        super(title, author, year);
        this.fileFormat = fileFormat;
        this.fileSizeMB = fileSizeMB;
    }

    @Override public String getCatalogueId()  { return "EB-" + title.replaceAll("\\s+","").substring(0,4).toUpperCase(); }
    @Override public String getCategory()     { return "E-Book"; }
    @Override public int    getMaxBorrowDays(){ return 7; }
    @Override public String getSummary() {
        return getCategory() + ": \"" + title + "\" by " + author + " (" + fileFormat + ", " + fileSizeMB + " MB)";
    }
}

class Journal extends LibraryItem {
    private String issn;
    private int volume;
    private int issue;

    public Journal(String title, String author, int year, String issn, int volume, int issue) {
        super(title, author, year);
        this.issn = issn;
        this.volume = volume;
        this.issue = issue;
    }

    @Override public String getCatalogueId()  { return "JN-" + volume + "-" + issue; }
    @Override public String getCategory()     { return "Journal"; }
    @Override public int    getMaxBorrowDays(){ return 3; }
    @Override public String getSummary() {
        return getCategory() + ": \"" + title + "\" Vol." + volume + " Issue " + issue + " ISSN:" + issn;
    }
}

// ============================================================
// LIBRARY MANAGER
// ============================================================
class Library {
    private String name;
    private ArrayList<LibraryItem> items = new ArrayList<>();

    public Library(String name) { this.name = name; }

    public void addItem(LibraryItem item) {
        items.add(item);
        System.out.println("[ADDED] " + item.getSummary());
    }

    public void displayAllItems() {
        System.out.println("\n=== " + name + " — CATALOGUE ===");
        System.out.printf("[CatID]  %-35s | %-18s | %-4s | Status%n", "Title", "Author", "Year");
        System.out.println("-".repeat(85));
        for (LibraryItem item : items) {
            item.displayStatus();
        }
    }

    public void search(String keyword) {
        System.out.println("\nSearch results for \"" + keyword + "\":");
        boolean found = false;
        for (LibraryItem item : items) {
            if (item.matchesKeyword(keyword)) {
                System.out.println("  > " + item.getSummary());
                found = true;
            }
        }
        if (!found) System.out.println("  No items match \"" + keyword + "\".");
    }

    public int countAvailable() {
        int count = 0;
        for (LibraryItem item : items) { if (item.isAvailable()) count++; }
        return count;
    }
}

// ============================================================
// MAIN CLASS
// ============================================================
public class LibrarySystem {

    public static void main(String[] args) {
        Library library = new Library("Nairobi University Library");

        System.out.println("=== ADDING ITEMS TO LIBRARY ===");
        library.addItem(new PhysicalBook("Effective Java", "Joshua Bloch", 2018, "978-0134685991", 412));
        library.addItem(new PhysicalBook("Clean Code", "Robert C. Martin", 2008, "978-0132350884", 464));
        library.addItem(new EBook("Java: The Complete Reference", "Herbert Schildt", 2022, "PDF", 12.5));
        library.addItem(new EBook("Head First Java", "Kathy Sierra", 2022, "EPUB", 8.3));
        library.addItem(new Journal("African Journal of Computer Science", "Various", 2026, "2345-6789", 12, 3));

        library.displayAllItems();

        System.out.println("\n=== BORROW & RETURN TESTS ===");
        LibraryItem book1 = new PhysicalBook("Design Patterns", "Gang of Four", 1994, "978-0201633610", 395);
        library.addItem(book1);
        book1.checkOut("Alice Mwangi");
        book1.checkOut("Bob Ochieng");   // Already borrowed
        book1.returnItem();
        book1.checkOut("Bob Ochieng");   // Now available

        System.out.println("\n=== KEYWORD SEARCH ===");
        library.search("Java");
        library.search("Martin");
        library.search("blockchain");    // Not found

        System.out.println("\n=== LIBRARY SUMMARY ===");
        System.out.println("Total items    : " + (library.countAvailable() + 1 + 1));
        System.out.println("Available items: " + library.countAvailable());
    }
}
