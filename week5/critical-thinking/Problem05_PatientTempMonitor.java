import java.util.Scanner;

/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 5)
 * Date: November 26, 2026
 *
 * Problem 5: Hospital Patient Temperature Monitoring (Kisumu)
 * Description: Reads 24 hourly patient temperatures into a double array, computes
 *              highest, lowest, average, identifies fever (>37.5C) and hypothermia
 *              (<36.0C) hours, and checks temperature stability (range <= 0.5C).
 */
public class Problem05_PatientTempMonitor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int HOURS = 24;
        double[] temperatures = new double[HOURS];

        System.out.println("=== KISUMU HOSPITAL 24-HOUR PATIENT TEMPERATURE MONITOR ===");
        for (int i = 0; i < HOURS; i++) {
            System.out.print("Enter temperature (C) for Hour " + (i + 1) + ": ");
            temperatures[i] = scanner.nextDouble();
        }

        double maxTemp = temperatures[0];
        double minTemp = temperatures[0];
        double sum = 0.0;

        for (int i = 0; i < HOURS; i++) {
            double temp = temperatures[i];
            if (temp > maxTemp) {
                maxTemp = temp;
            }
            if (temp < minTemp) {
                minTemp = temp;
            }
            sum += temp;
        }

        double avgTemp = sum / HOURS;
        boolean isStable = (maxTemp - minTemp) <= 0.5;

        System.out.println("\n=== 24-HOUR TEMPERATURE REPORT ===");
        System.out.printf("Highest Temperature : %.2f C%n", maxTemp);
        System.out.printf("Lowest Temperature  : %.2f C%n", minTemp);
        System.out.printf("Average Temperature : %.2f C%n", avgTemp);
        System.out.printf("Temperature Range   : %.2f C (%s)%n",
                (maxTemp - minTemp), isStable ? "STABLE - within 0.5 C" : "UNSTABLE - varies > 0.5 C");

        System.out.print("Fever hours (> 37.5 C)       : ");
        boolean hadFever = false;
        for (int i = 0; i < HOURS; i++) {
            if (temperatures[i] > 37.5) {
                System.out.print("Hour " + (i + 1) + " (" + temperatures[i] + " C)  ");
                hadFever = true;
            }
        }
        if (!hadFever) {
            System.out.print("None");
        }
        System.out.println();

        System.out.print("Hypothermia hours (< 36.0 C) : ");
        boolean hadHypothermia = false;
        for (int i = 0; i < HOURS; i++) {
            if (temperatures[i] < 36.0) {
                System.out.print("Hour " + (i + 1) + " (" + temperatures[i] + " C)  ");
                hadHypothermia = true;
            }
        }
        if (!hadHypothermia) {
            System.out.print("None");
        }
        System.out.println();

        scanner.close();
    }
}
