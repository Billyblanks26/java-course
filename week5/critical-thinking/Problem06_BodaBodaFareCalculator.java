import java.util.Scanner;

/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 5)
 * Date: November 26, 2026
 *
 * Problem 6: Boda Boda Ride Fare Calculator (Eldoret)
 * Description: Calculates ride fares using base fare, extra km charge, night
 *              surcharge, rush-hour surcharge, and rain fee across multiple rides
 *              until distance 0 is entered.
 */
public class Problem06_BodaBodaFareCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double totalEarnings = 0.0;
        int rideCount = 0;

        System.out.println("=== ELDORET BODA BODA FARE CALCULATOR ===");

        while (true) {
            System.out.print("\nEnter ride distance in km (0 to finish): ");
            double distance = scanner.nextDouble();

            if (distance == 0) {
                break;
            }
            if (distance < 0) {
                System.out.println("[ERROR] Distance cannot be negative.");
                continue;
            }

            System.out.print("Enter hour of day (0-23): ");
            int hour = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (hour < 0 || hour > 23) {
                System.out.println("[ERROR] Hour must be between 0 and 23.");
                continue;
            }

            System.out.print("Is it raining? (yes/no): ");
            String rainInput = scanner.nextLine().trim().toLowerCase();
            boolean isRaining = rainInput.equals("yes") || rainInput.equals("y");

            // Base fare covers first 2 km; extra distance is KSh 20 per km beyond 2 km
            double baseFare = 50.0;
            double extraDistanceCharge = (distance > 2.0) ? (distance - 2.0) * 20.0 : 0.0;
            double distanceSubtotal = baseFare + extraDistanceCharge;

            // Determine time-of-day surcharge (Night: 10 PM - 6 AM; Rush hour: 7-9 AM, 5-7 PM)
            double timeSurchargeRate = 0.0;
            String timeLabel = "Normal Hours (0%)";
            if (hour >= 22 || hour < 6) {
                timeSurchargeRate = 0.50;
                timeLabel = "Night Surcharge (50%)";
            } else if ((hour >= 7 && hour <= 9) || (hour >= 17 && hour <= 19)) {
                timeSurchargeRate = 0.25;
                timeLabel = "Rush Hour Surcharge (25%)";
            }

            double timeSurcharge = distanceSubtotal * timeSurchargeRate;
            double rainCharge = isRaining ? 30.0 : 0.0;
            double totalFare = distanceSubtotal + timeSurcharge + rainCharge;

            rideCount++;
            totalEarnings += totalFare;

            System.out.println("\n--- FARE BREAKDOWN (Ride #" + rideCount + ") ---");
            System.out.printf("Base Fare (first 2 km)   : KSh %.2f%n", baseFare);
            System.out.printf("Extra Distance Charge    : KSh %.2f%n", extraDistanceCharge);
            System.out.printf("%-25s: KSh %.2f%n", timeLabel, timeSurcharge);
            System.out.printf("Rain Charge              : KSh %.2f%n", rainCharge);
            System.out.printf("TOTAL FARE               : KSh %.2f%n", totalFare);
        }

        System.out.println("\n=== DAILY EARNINGS SUMMARY ===");
        System.out.println("Total Rides    : " + rideCount);
        System.out.printf("Total Earnings : KSh %.2f%n", totalEarnings);

        scanner.close();
    }
}
