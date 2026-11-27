import java.util.Scanner;

/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 5)
 * Date: November 26, 2026
 *
 * Problem 8: Airtime Reseller Inventory System (Thika)
 * Description: Uses parallel arrays for airtime denominations and quantities,
 *              supports selling, restocking, and viewing stock via a menu,
 *              triggers low-stock warnings (< 5 units), and prints total stock
 *              value on exit.
 */
public class Problem08_AirtimeResellerInventory {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] denominations = {10, 20, 50, 100, 250, 500};
        int[] quantities = {20, 15, 12, 10, 6, 4};

        int choice;
        do {
            System.out.println("\n=== THIKA AIRTIME RESELLER INVENTORY ===");
            System.out.println("1. Sell Airtime");
            System.out.println("2. Restock Airtime");
            System.out.println("3. View Current Inventory");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                case 2:
                    System.out.print("Enter denomination (10, 20, 50, 100, 250, 500): ");
                    int denom = scanner.nextInt();
                    int idx = -1;
                    for (int i = 0; i < denominations.length; i++) {
                        if (denominations[i] == denom) {
                            idx = i;
                            break;
                        }
                    }
                    if (idx == -1) {
                        System.out.println("[ERROR] Invalid denomination.");
                        break;
                    }

                    System.out.print("Enter quantity: ");
                    int qty = scanner.nextInt();
                    if (qty <= 0) {
                        System.out.println("[ERROR] Quantity must be positive.");
                        break;
                    }

                    if (choice == 1) {
                        if (qty > quantities[idx]) {
                            System.out.println("[DECLINED] Insufficient stock! Available: " + quantities[idx]);
                        } else {
                            quantities[idx] -= qty;
                            System.out.println("[OK] Sold " + qty + " x KSh " + denom
                                    + " (Sale value: KSh " + (qty * denom) + ")");
                        }
                    } else {
                        quantities[idx] += qty;
                        System.out.println("[OK] Restocked " + qty + " x KSh " + denom
                                + ". New stock: " + quantities[idx]);
                    }

                    // Check for low stock (< 5 units) across all denominations
                    for (int i = 0; i < denominations.length; i++) {
                        if (quantities[i] < 5) {
                            System.out.println("[LOW STOCK WARNING] KSh " + denominations[i]
                                    + " vouchers down to " + quantities[i] + " unit(s)!");
                        }
                    }
                    break;

                case 3:
                    printInventory(denominations, quantities);
                    break;

                case 4:
                    System.out.println("\n=== FINAL INVENTORY REPORT ===");
                    printInventory(denominations, quantities);
                    break;

                default:
                    System.out.println("[ERROR] Invalid choice. Please enter 1-4.");
                    break;
            }
        } while (choice != 4);

        scanner.close();
    }

    private static void printInventory(int[] denominations, int[] quantities) {
        int totalValue = 0;
        System.out.println("\nDenomination | Quantity | Value (KSh) | Alert");
        System.out.println("-------------|----------|-------------|----------");
        for (int i = 0; i < denominations.length; i++) {
            int value = denominations[i] * quantities[i];
            totalValue += value;
            String alert = (quantities[i] < 5) ? "LOW STOCK" : "OK";
            System.out.printf("KSh %-8d | %-8d | %-11d | %s%n",
                    denominations[i], quantities[i], value, alert);
        }
        System.out.println("Total Stock Value: KSh " + totalValue);
    }
}
