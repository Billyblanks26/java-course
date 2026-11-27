import java.util.Scanner;

/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 5)
 * Date: November 26, 2026
 *
 * Problem 9: Water Bill Calculator for Nairobi Residents
 * Description: Calculates progressive tiered water charges, adds KSh 200 fixed
 *              service charge and 75% sewerage charge, prints an itemized bill,
 *              and processes multiple customers until -1 is entered.
 */
public class Problem09_NairobiWaterBillCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double SERVICE_CHARGE = 200.0;

        System.out.println("=== NAIROBI WATER BILL CALCULATOR ===");

        while (true) {
            System.out.print("\nEnter water consumption in m3 (-1 to exit): ");
            double units = scanner.nextDouble();

            if (units == -1) {
                System.out.println("Exiting Nairobi Water Bill Calculator.");
                break;
            }

            if (units < 0) {
                System.out.println("[ERROR] Consumption cannot be negative.");
                continue;
            }

            double waterCharge;
            if (units <= 6) {
                waterCharge = units * 50.0;
            } else if (units <= 16) {
                waterCharge = (6 * 50.0) + ((units - 6) * 80.0);
            } else if (units <= 36) {
                waterCharge = (6 * 50.0) + (10 * 80.0) + ((units - 16) * 120.0);
            } else {
                waterCharge = (6 * 50.0) + (10 * 80.0) + (20 * 120.0) + ((units - 36) * 150.0);
            }

            double sewerageCharge = 0.75 * waterCharge;
            double totalBill = waterCharge + SERVICE_CHARGE + sewerageCharge;

            System.out.println("\n--- ITEMIZED WATER BILL ---");
            System.out.printf("Consumption          : %.2f m3%n", units);
            System.out.printf("Tiered Water Charge  : KSh %.2f%n", waterCharge);
            System.out.printf("Sewerage Charge (75%%): KSh %.2f%n", sewerageCharge);
            System.out.printf("Fixed Service Charge : KSh %.2f%n", SERVICE_CHARGE);
            System.out.println("-------------------------------");
            System.out.printf("TOTAL AMOUNT DUE     : KSh %.2f%n", totalBill);
        }

        scanner.close();
    }
}
