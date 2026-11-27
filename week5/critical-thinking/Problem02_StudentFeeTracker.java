import java.util.Scanner;

/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 5)
 * Date: November 26, 2026
 *
 * Problem 2: Student Fee Payment Tracker (Nakuru College)
 * Description: Tracks semester fee payments (KSh 45,000) for 8 students using
 *              parallel arrays, validates indices and overpayment, and displays
 *              paid and outstanding student lists upon entering -1.
 */
public class Problem02_StudentFeeTracker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final double REQUIRED_FEE = 45000.0;
        String[] students = {
            "Alice Mwangi", "Brian Ochieng", "Charity Wanjiku", "David Kiprop",
            "Esther Chebet", "Felix Mutua", "Grace Akinyi", "Henry Kamau"
        };
        double[] amountPaid = new double[students.length];

        System.out.println("=== NAKURU COLLEGE FEE PAYMENT TRACKER ===");
        System.out.println("Semester Fee Required: KSh " + REQUIRED_FEE);
        System.out.println("Student Index Guide:");
        for (int i = 0; i < students.length; i++) {
            System.out.println("  [" + i + "] " + students[i]);
        }

        while (true) {
            System.out.print("\nEnter student index (0-7), or -1 to finish: ");
            int index = scanner.nextInt();

            if (index == -1) {
                break;
            }

            if (index < 0 || index >= students.length) {
                System.out.println("[ERROR] Invalid student index. Enter 0 through 7.");
                continue;
            }

            double remaining = REQUIRED_FEE - amountPaid[index];
            if (remaining <= 0) {
                System.out.println("[INFO] " + students[index] + " has already paid in full.");
                continue;
            }

            System.out.print("Enter payment amount for " + students[index] + " (Balance: KSh " + remaining + "): ");
            double payment = scanner.nextDouble();

            if (payment <= 0) {
                System.out.println("[ERROR] Payment amount must be positive.");
            } else if (payment > remaining) {
                System.out.printf("[ERROR] Overpayment rejected! Maximum payable is KSh %.2f%n", remaining);
            } else {
                amountPaid[index] += payment;
                System.out.printf("[OK] Recorded KSh %.2f. New balance: KSh %.2f%n",
                        payment, REQUIRED_FEE - amountPaid[index]);
            }
        }

        System.out.println("\n=== ALL STUDENT FEE RECORDS ===");
        System.out.printf("%-18s %-14s %-14s %-15s%n", "Student", "Paid (KSh)", "Balance (KSh)", "Status");
        System.out.println("---------------------------------------------------------------");

        for (int i = 0; i < students.length; i++) {
            double balance = REQUIRED_FEE - amountPaid[i];
            String status;
            if (balance == 0) {
                status = "Fully Paid";
            } else if (amountPaid[i] > 0) {
                status = "Partially Paid";
            } else {
                status = "Not Paid";
            }
            System.out.printf("%-18s %-14.2f %-14.2f %-15s%n",
                    students[i], amountPaid[i], balance, status);
        }

        System.out.println("\n--- Fully Paid Students ---");
        boolean anyFull = false;
        for (int i = 0; i < students.length; i++) {
            if (amountPaid[i] == REQUIRED_FEE) {
                System.out.println(" * " + students[i]);
                anyFull = true;
            }
        }
        if (!anyFull) {
            System.out.println(" (None)");
        }

        System.out.println("\n--- Students with Outstanding Balances ---");
        boolean anyOutstanding = false;
        for (int i = 0; i < students.length; i++) {
            if (amountPaid[i] < REQUIRED_FEE) {
                System.out.printf(" * %s (Owes KSh %.2f)%n", students[i], REQUIRED_FEE - amountPaid[i]);
                anyOutstanding = true;
            }
        }
        if (!anyOutstanding) {
            System.out.println(" (None)");
        }

        scanner.close();
    }
}
