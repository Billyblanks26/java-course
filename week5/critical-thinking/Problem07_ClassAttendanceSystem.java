import java.util.Random;

/**
 * Student Name: Bill Waweru
 * Registration Number: 26ZAD201366
 * Course: Object-Oriented Programming (Week 5)
 * Date: November 26, 2026
 *
 * Problem 7: Class Attendance and Exam Eligibility System
 * Description: Uses a 2D array int[10][20] (10 students x 20 lectures) to track
 *              attendance (1 = present, 0 = absent), computes per-student
 *              attendance percentages, checks 75% exam eligibility, counts
 *              eligible/ineligible students, and identifies the lowest-attended lecture.
 */
public class Problem07_ClassAttendanceSystem {

    public static void main(String[] args) {
        final int STUDENTS = 10;
        final int LECTURES = 20;
        final double REQUIRED_PERCENTAGE = 75.0;

        int[][] attendance = new int[STUDENTS][LECTURES];
        Random random = new Random(2026); // Fixed seed for reproducible demonstration

        // Populate attendance: ~80% probability of presence
        for (int s = 0; s < STUDENTS; s++) {
            for (int l = 0; l < LECTURES; l++) {
                attendance[s][l] = (random.nextDouble() < 0.80) ? 1 : 0;
            }
        }

        int eligibleCount = 0;
        int ineligibleCount = 0;

        System.out.println("=== CLASS ATTENDANCE & EXAM ELIGIBILITY REPORT ===");
        System.out.printf("%-12s %-18s %-14s %-15s%n",
                "Student ID", "Lectures Attended", "Percentage", "Status");
        System.out.println("----------------------------------------------------------------");

        for (int s = 0; s < STUDENTS; s++) {
            int presentCount = 0;
            for (int l = 0; l < LECTURES; l++) {
                presentCount += attendance[s][l];
            }
            double percentage = (presentCount * 100.0) / LECTURES;
            boolean isEligible = percentage >= REQUIRED_PERCENTAGE;

            if (isEligible) {
                eligibleCount++;
            } else {
                ineligibleCount++;
            }

            System.out.printf("STD-%03d      %-18s %-13.1f%% %-15s%n",
                    (s + 1), (presentCount + " / " + LECTURES), percentage,
                    isEligible ? "ELIGIBLE" : "NOT ELIGIBLE");
        }

        // Identify the lecture with the lowest attendance (column sum analysis)
        int lowestLectureIndex = 0;
        int lowestLectureAttendance = STUDENTS + 1;
        for (int l = 0; l < LECTURES; l++) {
            int lectureSum = 0;
            for (int s = 0; s < STUDENTS; s++) {
                lectureSum += attendance[s][l];
            }
            if (lectureSum < lowestLectureAttendance) {
                lowestLectureAttendance = lectureSum;
                lowestLectureIndex = l;
            }
        }

        System.out.println("\n=== SUMMARY ===");
        System.out.println("Eligible Students   : " + eligibleCount);
        System.out.println("Ineligible Students : " + ineligibleCount);
        System.out.println("Lowest Attendance   : Lecture " + (lowestLectureIndex + 1)
                + " (" + lowestLectureAttendance + " / " + STUDENTS + " students)");
    }
}
