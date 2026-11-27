import java.util.Scanner;

/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 5)
 * Date: November 26, 2026
 *
 * Problem 1: M-Pesa Agent Float Management (Kawangware)
 * Description: Tracks daily M-Pesa agent float starting at KSh 50,000, processes
 *              deposits and withdrawals, guards against negative float or
 *              invalid amounts, warns outside safe bounds (10,000 - 100,000),
 *              and prints a daily summary.
 */
public class Problem01_MpesaFloatManager {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double floatBalance = 50000.0;
        final double MIN_SAFE_FLOAT = 10000.0;
        final double MAX_SAFE_FLOAT = 100000.0;

        int depositCount = 0;
        int withdrawalCount = 0;
        double totalDeposited = 0.0;
        double totalWithdrawn = 0.0;

        System.out.println("=== KAWANGWARE M-PESA AGENT FLOAT MANAGER ===");
        System.out.printf("Opening Float Balance: KSh %.2f%n", floatBalance);
        System.out.print("Enter number of transactions to process: ");
        int numTransactions = scanner.nextInt();

        for (int i = 1; i <= numTransactions; i++) {
            System.out.println("\n--- Transaction " + i + " of " + numTransactions + " ---");
            System.out.print("Enter type (1 = Deposit, 2 = Withdrawal): ");
            int type = scanner.nextInt();

            System.out.print("Enter amount (KSh): ");
            double amount = scanner.nextDouble();

            if (amount <= 0) {
                System.out.println("[INVALID] Transaction amount must be positive. Skipped.");
                continue;
            }

            if (type == 1) {
                // Customer deposits cash: agent cash float increases
                floatBalance += amount;
                depositCount++;
                totalDeposited += amount;
                System.out.printf("Deposit processed. New Float Balance: KSh %.2f%n", floatBalance);
            } else if (type == 2) {
                // Customer withdraws cash: agent pays cash, float decreases
                if (amount > floatBalance) {
                    System.out.printf("[DECLINED] Insufficient float (Available: KSh %.2f).%n", floatBalance);
                } else {
                    floatBalance -= amount;
                    withdrawalCount++;
                    totalWithdrawn += amount;
                    System.out.printf("Withdrawal processed. New Float Balance: KSh %.2f%n", floatBalance);
                }
            } else {
                System.out.println("[INVALID] Unknown transaction type. Use 1 or 2.");
                continue;
            }

            // Check safe float thresholds
            if (floatBalance < MIN_SAFE_FLOAT) {
                System.out.println("[WARNING] Float below KSh 10,000! Rebalance required (add cash).");
            } else if (floatBalance > MAX_SAFE_FLOAT) {
                System.out.println("[WARNING] Float exceeds KSh 100,000! Rebalance required (bank excess cash).");
            }
        }

        System.out.println("\n=== END OF DAY SUMMARY ===");
        System.out.println("Total Deposits     : " + depositCount + " (KSh " + String.format("%.2f", totalDeposited) + ")");
        System.out.println("Total Withdrawals  : " + withdrawalCount + " (KSh " + String.format("%.2f", totalWithdrawn) + ")");
        System.out.printf("Closing Float      : KSh %.2f%n", floatBalance);

        scanner.close();
    }
}
