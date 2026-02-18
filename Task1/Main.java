import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGameNikita {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int score = 0;   
        String playAgain;

        
        do {
            int number = rand.nextInt(100) + 1; 
            int attempts = 0;
            int maxAttempts = 5;
            boolean guessedCorrectly = false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have only " + maxAttempts + " attempts!");

            while (attempts < maxAttempts) {
                System.out.print("Enter guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == number) {
                    System.out.println(" Correct You guessed the number in " + attempts + " attempts.");
                    score++;
                    guessedCorrectly = true;
                    break;
                } 
                else if (guess > number) {
                    System.out.println("Too High!");
                } 
                else {
                    System.out.println("Too Low!");
                }

                System.out.println("Attempts left: " + (maxAttempts - attempts));
            }

            if (!guessedCorrectly) {
                System.out.println(" You lost! The correct number was: " + number);
            }

            System.out.println("Your current score: " + score);

            System.out.print("\nDo you want to play again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\nFinal Score: " + score);
        System.out.println("Thanks for playing my game!");

        sc.close();
    }
}
