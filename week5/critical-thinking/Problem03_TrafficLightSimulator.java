import java.util.Scanner;

/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 5)
 * Date: November 26, 2026
 *
 * Problem 3: Traffic Light Simulation for a Busy Nairobi Junction
 * Description: Simulates Green (30s or 45s in rush hour), Yellow (5s), and Red (25s)
 *              using modulus arithmetic to determine light color and remaining time
 *              at each second, and counts complete cycles.
 */
public class Problem03_TrafficLightSimulator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== NAIROBI JUNCTION TRAFFIC LIGHT SIMULATOR ===");
        System.out.print("Is it rush hour? (yes/no): ");
        String rushInput = scanner.nextLine().trim().toLowerCase();
        boolean isRushHour = rushInput.equals("yes") || rushInput.equals("y");

        int greenDuration = isRushHour ? 45 : 30;
        int yellowDuration = 5;
        int redDuration = 25;
        int cycleDuration = greenDuration + yellowDuration + redDuration;

        System.out.print("Enter total simulation time in seconds: ");
        int totalSeconds = scanner.nextInt();

        if (totalSeconds <= 0) {
            System.out.println("Simulation time must be positive.");
            scanner.close();
            return;
        }

        System.out.println("\nTimings -> GREEN: " + greenDuration + "s, YELLOW: " + yellowDuration + "s, RED: " + redDuration + "s");
        System.out.println("Cycle length: " + cycleDuration + " seconds\n");

        for (int sec = 0; sec < totalSeconds; sec++) {
            int posInCycle = sec % cycleDuration;
            String color;
            int remainingInPhase;

            if (posInCycle < greenDuration) {
                color = "GREEN";
                remainingInPhase = greenDuration - posInCycle;
            } else if (posInCycle < greenDuration + yellowDuration) {
                color = "YELLOW";
                remainingInPhase = (greenDuration + yellowDuration) - posInCycle;
            } else {
                color = "RED";
                remainingInPhase = cycleDuration - posInCycle;
            }

            System.out.printf("Second %3d | Light: %-6s | Remaining in phase: %2ds%n",
                    (sec + 1), color, remainingInPhase);
        }

        int completeCycles = totalSeconds / cycleDuration;
        int leftoverSeconds = totalSeconds % cycleDuration;

        System.out.println("\n=== SIMULATION SUMMARY ===");
        System.out.println("Complete cycles : " + completeCycles);
        System.out.println("Partial cycle   : " + leftoverSeconds + " second(s) into next cycle");

        scanner.close();
    }
}
