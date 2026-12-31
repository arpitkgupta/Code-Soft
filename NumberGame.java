import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    private static final int MAX_ATTEMPTS = 7; // Maximum attempts per round
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;

    private static Scanner scanner = new Scanner(System.in);
    private static Random random = new Random();

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("       WELCOME TO NUMBER GAME     ");
        System.out.println("==================================");
        System.out.println("Guess a number between " + MIN_NUMBER + " and " + MAX_NUMBER);
        System.out.println("You have " + MAX_ATTEMPTS + " attempts per round.");
        System.out.println();

        int totalRounds = 0;
        int roundsWon = 0;
        int totalAttempts = 0;
        int attemptsInWins = 0;

        boolean playAgain = true;

        while (playAgain) {
            totalRounds++;
            System.out.println("\n--- ROUND " + totalRounds + " ---");

            // Generate random number for this round
            int targetNumber = generateRandomNumber(MIN_NUMBER, MAX_NUMBER);
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("I've chosen a number. Can you guess it?");

            // Game loop for current round
            while (attempts < MAX_ATTEMPTS && !guessedCorrectly) {
                attempts++;
                totalAttempts++;

                System.out.print("Attempt " + attempts + "/" + MAX_ATTEMPTS + ": Enter your guess: ");
                int userGuess = getUserGuess();

                // Compare guess with target number
                if (userGuess == targetNumber) {
                    System.out.println("Congratulations! You guessed it correctly!");
                    System.out.println("The number was: " + targetNumber);
                    System.out.println("You got it in " + attempts + " attempt(s).");
                    guessedCorrectly = true;
                    roundsWon++;
                    attemptsInWins += attempts;
                } else if (userGuess > targetNumber) {
                    System.out.println("Too high! Try a lower number.");
                } else {
                    System.out.println("Too low! Try a higher number.");
                }

                // Show remaining attempts
                if (attempts < MAX_ATTEMPTS && !guessedCorrectly) {
                    System.out.println("You have " + (MAX_ATTEMPTS - attempts) + " attempt(s) left.");
                }
            }

            // If user didn't guess correctly
            if (!guessedCorrectly) {
                System.out.println("\nSorry, you've used all " + MAX_ATTEMPTS + " attempts.");
                System.out.println("The correct number was: " + targetNumber);
            }

            // Ask if user wants to play again
            playAgain = askPlayAgain();
        }

        // Display final score
        displayFinalScore(totalRounds, roundsWon, totalAttempts, attemptsInWins);

        System.out.println("Thanks for playing! Goodbye!");
        scanner.close();
    }

    private static int generateRandomNumber(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    private static int getUserGuess() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int guess = Integer.parseInt(input);

                if (guess < MIN_NUMBER || guess > MAX_NUMBER) {
                    System.out.print("Please enter a number between " + MIN_NUMBER + " and " + MAX_NUMBER + ": ");
                    continue;
                }

                return guess;
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number: ");
            }
        }
    }

    private static boolean askPlayAgain() {
        while (true) {
            System.out.print("\nWould you like to play again? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();

            if (response.equals("y") || response.equals("yes")) {
                return true;
            } else if (response.equals("n") || response.equals("no")) {
                return false;
            } else {
                System.out.println("Please enter 'y' for yes or 'n' for no.");
            }
        }
    }

    private static void displayFinalScore(int totalRounds, int roundsWon, int totalAttempts, int attemptsInWins) {
        System.out.println("\n==================================");
        System.out.println("           FINAL SCORE            ");
        System.out.println("==================================");
        System.out.println("Total Rounds Played: " + totalRounds);
        System.out.println("Rounds Won: " + roundsWon);
        System.out.println("Rounds Lost: " + (totalRounds - roundsWon));
        System.out.println("Total Attempts: " + totalAttempts);

        if (totalRounds > 0) {
            double winPercentage = ((double) roundsWon / totalRounds) * 100;
            System.out.printf("Win Percentage: %.1f%%\n", winPercentage);

            if (roundsWon > 0) {
                double avgAttemptsPerWin = (double) attemptsInWins / roundsWon;
                System.out.printf("Average Attempts per Win: %.1f\n", avgAttemptsPerWin);
            }
        }

        System.out.println("----------------------------------");

        if (totalRounds > 0) {
            double performance = ((double) roundsWon / totalRounds) * 100;
            String rating;
            if (performance >= 80) {
                rating = "5/5, excellent!";
            } else if (performance >= 60) {
                rating = "4/5, good job!";
            } else if (performance >= 40) {
                rating = "3/5, fair performance";
            } else if (performance >= 20) {
                rating = "2/5, keep practicing!";
            } else {
                rating = "1/5, don't give up!";
            }
            System.out.println("Performance Rating: " + rating);
        }
    }
}
