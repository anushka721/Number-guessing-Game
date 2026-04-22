import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int score = 0;
        boolean playAgain = true;

        System.out.println("🎮 Welcome to Number Guessing Game!");
        while (playAgain) {

            int number = rand.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 7;
            boolean guessed = false;

            System.out.println("\n🔢 Guess a number between 1 and 100");
            System.out.println("🎯 You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {

                System.out.print("Enter your guess: ");

                // Input validation
                if (!sc.hasNextInt()) {
                    System.out.println("⚠️ Please enter a valid number!");
                    sc.next();
                    continue;
                }

                int guess = sc.nextInt();
                attempts++;

                if (guess < 1 || guess > 100) {
                    System.out.println("❌ Enter number between 1 and 100 only!");
                    continue;
                }

                if (guess == number) {
                    System.out.println("✅ Correct! You guessed it in " + attempts + " attempts.");

                    int roundScore = (maxAttempts - attempts + 1) * 10;
                    score += roundScore;

                    System.out.println("⭐ You earned: " + roundScore + " points");
                    guessed = true;
                    break;

                } else if (guess > number) {
                    System.out.println("📉 Too high!");
                } else {
                    System.out.println("📈 Too low!");
                }
            }

            if (!guessed) {
                System.out.println("❌ You lost! The number was: " + number);
            }

            System.out.println("🏆 Current Score: " + score);

            // ✅ Corrected part
            System.out.print("🔁 Play again? (yes/no): ");
            String choice = sc.next();

            playAgain = choice.equalsIgnoreCase("yes");
        }

        System.out.println("\n🎯 Final Score: " + score);
        System.out.println("👋 Thanks for playing!");

        sc.close();
    }
}