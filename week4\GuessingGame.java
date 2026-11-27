/**
 * Practical Session 4 - Task 1: The while Loop - Guessing Game
 * Continues prompting the user until they guess a random number between 1 and 100.
 * @author Bill Waweru
 * @regNo 26ZAD201366
 * @date 2026-11-26
 */
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Generate a random number between 1 and 100
        int secretNumber = (int) (Math.random() * 100) + 1;

        // Initialize guess to 0 so the while condition (guess != secretNumber) starts true
        int guess = 0;

        // Track number of attempts
        int attempts = 0;

        System.out.println("========================================");
        System.out.println("         NUMBER GUESSING GAME");
        System.out.println("========================================");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("Can you guess it?\n");

        while (guess != secretNumber) {
            attempts++;
            System.out.print("Attempt " + attempts + " - Enter your guess: ");
            guess = scanner.nextInt();

            if (guess < secretNumber) {
                System.out.println("Too low! Try again.\n");
            } else if (guess > secretNumber) {
                System.out.println("Too high! Try again.\n");
            } else {
                System.out.println("\nCongratulations! You guessed it!");
                System.out.println("The number was: " + secretNumber);
                System.out.println("You took " + attempts + " attempt(s).");
            }
        }

        scanner.close();
    }
}
