import java.util.Scanner;
import java.util.Random;

public class numberGuessingGame {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess, attempts = 0, randomNumber = random.nextInt(1, 11);

        System.out.println("Number Guessing Game");
        System.out.println("Guess a number between 1-10");

        do {

            System.out.print("Enter a guess:- ");
            guess = scanner.nextInt();
            attempts++;

            if (guess < randomNumber) {

                System.out.println("TOO LOW! try again.");

            } else if (guess > randomNumber) {

                System.out.println("TOO HIGH! try again.");
            }

        } while (guess != randomNumber);

        System.out.printf("Correct the number was %d \n", randomNumber);
        System.out.printf("number of attempts:- %d", attempts);
        
        scanner.close();
    }
}