import java.util.Random;
import java.util.Scanner;

public class numberGuessGame {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int startNumber = 1;
        int endNumber = 100;

        int maxGuess = 7;

        int totalGuess = 0;
        int roundWon = 0;


        System.out.println("====== Welcome to the Number Guess Game ======");
        boolean playAgain = true;

        do{
            totalGuess++;
            int randomGuess = random.nextInt(endNumber - startNumber) + startNumber;
            int attempts = 0;
            boolean validGuess = false;
            System.out.println("\n--- Round " + totalGuess + " ---");
            System.out.println("I have chosen a number between " + startNumber + " and " + endNumber + ". Try to guess it.");
            System.out.println("You have " + maxGuess + " attempts to guess it. Good luck!");
          while (attempts < maxGuess){
              System.out.print("Attempt #" + (attempts + 1) + " - Enter your guess: " );

              if (input.hasNextInt()){
                  int userGuess = input.nextInt();
                  attempts++;
                  if (userGuess == randomGuess){
                      System.out.println("Congratulations! You guessed the correct number in " + attempts + " attempts. ");
                      validGuess =  true;
                      roundWon++;
                      break;
                  } else if (userGuess < randomGuess) {
                      System.out.println("Too low!");

                  }
                  else {
                      System.out.println("Too high!");
                  }
              } else {
                  System.out.println("Invalid input. Please enter a valid number.");

              }

              }
          if (!validGuess){
              System.out.println("\n Out of attempts.  The correct number was: " + randomGuess);
          }
          System.out.print("\n Do you want to play again? (yes/no): ");
          String response = input.next().trim().toLowerCase();
          playAgain = response.startsWith("y");




        } while (playAgain);

        System.out.println("\n========== GAME OVER ========");
        System.out.println("Total Rounds Played: " + totalGuess);
        System.out.println("Round Won: " + roundWon);
        System.out.println("Final Score " + roundWon + " / " +  totalGuess);
        System.out.println("===========================================");

        input.close();


    }
}
