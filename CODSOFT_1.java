import java.util.Random;
import java.util.Scanner;

public class task1 {

    public static void main(String[] args) {

        // basic setup
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        boolean playAgain = true;

        System.out.println("Number Guessing Game");

        while (playAgain) {

            // generate random number between 1 and 100
            int targetNumber = random.nextInt(100) + 1;

            int maxAttempts = 5; // limit attempts
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nGuess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            // guessing loop
            while (attempts < maxAttempts) {

                System.out.print("Enter your guess: ");

                if (!scanner.hasNextInt()) {
                    // handle invalid input safely
                    System.out.println("Please enter a valid number.");
                    scanner.next(); // clear wrong input
                    continue;
                }

                int guess = scanner.nextInt();
                attempts++;

                if (guess == targetNumber) {
                    System.out.println("Correct!");
                    guessedCorrectly = true;
                    score++;
                    break;
                } else if (guess > targetNumber) {
                    System.out.println("Too high.");
                } else {
                    System.out.println("Too low.");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("Out of attempts. Number was: " + targetNumber);
            }

            System.out.println("Current score: " + score);

            // ask for next round
            System.out.print("Play again? (y/n): ");
            String input = scanner.next();

            if (!input.equalsIgnoreCase("y")) {
                playAgain = false;
            }
        }

        System.out.println("Game ended. Final score: " + score);
        scanner.close();
    }
}
