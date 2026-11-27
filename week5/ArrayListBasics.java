import java.util.ArrayList;

/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 5)
 * Date: November 26, 2026
 *
 * Program: ArrayListBasics.java
 * Description: Demonstrates ArrayList creation, add, get, size, contains,
 *              indexOf, remove, set, iteration, clear, and wrapper classes
 *              (Integer) with autoboxing and unboxing.
 */
public class ArrayListBasics {

    public static void main(String[] args) {
        // ============================================================
        // SECTION 1: CREATING AN ARRAYLIST
        // ============================================================
        ArrayList<String> names = new ArrayList<>();

        // ============================================================
        // SECTION 2: ADDING ELEMENTS - add()
        // ============================================================
        System.out.println("=== ADDING ELEMENTS ===");
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        System.out.println("After adding: " + names);

        // Add at specific index (shifts subsequent elements to the right)
        names.add(1, "Diana");
        System.out.println("After adding Diana at index 1: " + names);

        // ============================================================
        // SECTION 3: ACCESSING ELEMENTS - get()
        // ============================================================
        System.out.println("\n=== ACCESSING ELEMENTS ===");
        System.out.println("First element: " + names.get(0));
        System.out.println("Element at index 2: " + names.get(2));
        System.out.println("Last element: " + names.get(names.size() - 1));

        // ============================================================
        // SECTION 4: SIZE - size()
        // ============================================================
        System.out.println("\n=== SIZE ===");
        System.out.println("Number of names: " + names.size());

        // ============================================================
        // SECTION 5: CHECKING FOR ELEMENTS - contains()
        // ============================================================
        System.out.println("\n=== CONTAINS ===");
        System.out.println("Contains Bob? " + names.contains("Bob"));
        System.out.println("Contains Eve? " + names.contains("Eve"));

        // ============================================================
        // SECTION 6: FINDING INDEX - indexOf()
        // ============================================================
        System.out.println("\n=== INDEX OF ===");
        System.out.println("Index of Charlie: " + names.indexOf("Charlie"));
        System.out.println("Index of Eve: " + names.indexOf("Eve"));

        // ============================================================
        // SECTION 7: REMOVING ELEMENTS - remove()
        // ============================================================
        System.out.println("\n=== REMOVING ELEMENTS ===");
        names.remove("Bob");
        System.out.println("After removing Bob: " + names);

        names.remove(0);
        System.out.println("After removing element at index 0: " + names);

        // ============================================================
        // SECTION 8: UPDATING ELEMENTS - set()
        // ============================================================
        System.out.println("\n=== UPDATING ELEMENTS ===");
        names.set(0, "Eve");
        System.out.println("After setting index 0 to Eve: " + names);

        // ============================================================
        // SECTION 9: ITERATING WITH A FOR LOOP
        // ============================================================
        System.out.println("\n=== ITERATING WITH TRADITIONAL FOR LOOP ===");
        for (int i = 0; i < names.size(); i++) {
            System.out.println("Index " + i + ": " + names.get(i));
        }

        // ============================================================
        // SECTION 10: ITERATING WITH ENHANCED FOR LOOP
        // ============================================================
        System.out.println("\n=== ITERATING WITH ENHANCED FOR LOOP ===");
        for (String name : names) {
            System.out.println("Name: " + name);
        }

        // ============================================================
        // SECTION 11: CLEARING THE LIST - clear()
        // ============================================================
        System.out.println("\n=== CLEARING THE LIST ===");
        names.clear();
        System.out.println("After clearing: " + names);
        System.out.println("Size after clearing: " + names.size());

        // ============================================================
        // SECTION 12: ARRAYLIST OF INTEGERS (WRAPPER CLASSES)
        // ============================================================
        System.out.println("\n=== ARRAYLIST OF INTEGERS ===");
        ArrayList<Integer> scores = new ArrayList<>();
        scores.add(85); // Autoboxing: int -> Integer
        scores.add(92);
        scores.add(78);
        System.out.println("Scores: " + scores);

        int firstScore = scores.get(0); // Unboxing: Integer -> int
        System.out.println("First score: " + firstScore);

        int total = 0;
        for (int score : scores) {
            total += score;
        }
        System.out.println("Total: " + total);
    }
}
