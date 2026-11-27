import java.util.ArrayList;
import java.util.Scanner;

/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 5)
 * Date: November 26, 2026
 *
 * Problem 10: Simple Library Book Management System (Nyeri)
 * Description: Manages a library collection using ArrayList<String> for titles
 *              and ArrayList<Boolean> for availability (true = available,
 *              false = borrowed), supporting Add, Borrow, Return, Display, Search,
 *              and summary counts.
 */
public class Problem10_LibraryBookManager {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> titles = new ArrayList<>();
        ArrayList<Boolean> available = new ArrayList<>();

        // Seed sample books
        titles.add("Effective Java");
        available.add(true);
        titles.add("Clean Code");
        available.add(true);
        titles.add("A Grain of Wheat");
        available.add(false);

        int choice;
        do {
            System.out.println("\n=== NYERI COMMUNITY LIBRARY SYSTEM ===");
            System.out.println("1. Add a Book");
            System.out.println("2. Borrow a Book");
            System.out.println("3. Return a Book");
            System.out.println("4. Display All Books");
            System.out.println("5. Search for a Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1-6): ");

            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter book title to add: ");
                    String newTitle = scanner.nextLine().trim();
                    if (newTitle.isEmpty()) {
                        System.out.println("[ERROR] Title cannot be empty.");
                    } else {
                        titles.add(newTitle);
                        available.add(true);
                        System.out.println("[OK] Added '" + newTitle + "' (Available).");
                    }
                    break;

                case 2:
                    System.out.print("Enter book title to borrow: ");
                    String borrowTitle = scanner.nextLine().trim();
                    int borrowIdx = findBookIndex(titles, borrowTitle);
                    if (borrowIdx == -1) {
                        System.out.println("[NOT FOUND] '" + borrowTitle + "' is not in the library.");
                    } else if (!available.get(borrowIdx)) {
                        System.out.println("[UNAVAILABLE] '" + titles.get(borrowIdx) + "' is already borrowed.");
                    } else {
                        available.set(borrowIdx, false);
                        System.out.println("[OK] You have borrowed '" + titles.get(borrowIdx) + "'.");
                    }
                    break;

                case 3:
                    System.out.print("Enter book title to return: ");
                    String returnTitle = scanner.nextLine().trim();
                    int returnIdx = findBookIndex(titles, returnTitle);
                    if (returnIdx == -1) {
                        System.out.println("[NOT FOUND] '" + returnTitle + "' is not in the library.");
                    } else if (available.get(returnIdx)) {
                        System.out.println("[INFO] '" + titles.get(returnIdx) + "' is already marked available.");
                    } else {
                        available.set(returnIdx, true);
                        System.out.println("[OK] Returned '" + titles.get(returnIdx) + "'. Thank you!");
                    }
                    break;

                case 4:
                    System.out.println("\n--- LIBRARY COLLECTION ---");
                    int availableCount = 0;
                    int borrowedCount = 0;
                    for (int i = 0; i < titles.size(); i++) {
                        boolean isAvail = available.get(i);
                        if (isAvail) {
                            availableCount++;
                        } else {
                            borrowedCount++;
                        }
                        System.out.printf("%d. %-30s [%s]%n",
                                (i + 1), titles.get(i), isAvail ? "Available" : "Borrowed");
                    }
                    System.out.printf("Summary -> Total: %d | Available: %d | Borrowed: %d%n",
                            titles.size(), availableCount, borrowedCount);
                    break;

                case 5:
                    System.out.print("Enter title keyword to search: ");
                    String query = scanner.nextLine().trim().toLowerCase();
                    boolean foundAny = false;
                    for (int i = 0; i < titles.size(); i++) {
                        if (titles.get(i).toLowerCase().contains(query)) {
                            System.out.println(" * " + titles.get(i) + " ["
                                    + (available.get(i) ? "Available" : "Borrowed") + "]");
                            foundAny = true;
                        }
                    }
                    if (!foundAny) {
                        System.out.println("[NOT FOUND] No matching books found.");
                    }
                    break;

                case 6:
                    System.out.println("Goodbye! Closing Nyeri Library System.");
                    break;

                default:
                    System.out.println("[ERROR] Invalid choice. Please enter 1-6.");
                    break;
            }
        } while (choice != 6);

        scanner.close();
    }

    private static int findBookIndex(ArrayList<String> titles, String target) {
        for (int i = 0; i < titles.size(); i++) {
            if (titles.get(i).equalsIgnoreCase(target)) {
                return i;
            }
        }
        return -1;
    }
}
