import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int score = 0;
        String playAgain = "yes";
        
        System.out.println("Welcome to Number Game! Guess 1 to 100");
        
        while(playAgain.equals("yes")) {
            int randomNumber = rand.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 10;
            boolean guessedCorrect = false;
            
            System.out.println("\nNew Round! You have 10 attempts.");
            
            while(attempts < maxAttempts && !guessedCorrect) {
                System.out.print("Enter your guess: ");
                int userGuess = sc.nextInt();
                attempts++;
                
                if(userGuess == randomNumber) {
                    System.out.println("Correct! You won in " + attempts + " attempts.");
                    score++;
                    guessedCorrect = true;
                } 
                else if(userGuess > randomNumber) {
                    System.out.println("Too High! Attempts left: " + (maxAttempts - attempts));
                } 
                else {
                    System.out.println("Too Low! Attempts left: " + (maxAttempts - attempts));
                }
            }
            
            if(!guessedCorrect) {
                System.out.println("Out of attempts! Number was: " + randomNumber);
            }
            
            System.out.println("Your Score: " + score);
            System.out.print("Play again? yes/no: ");
            playAgain = sc.next();
        }
        
        System.out.println("Final Score: " + score + ". Thanks for playing!");
        sc.close();
    }
}
