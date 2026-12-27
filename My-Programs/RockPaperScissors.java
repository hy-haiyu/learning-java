import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {
    public static void main(String[] args) {

        // Rock Paper Scissors Game

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"rock", "paper", "scissors"};
        String playerChoice, computerChoice, playAgain = "yes";

        do {

        System.out.print("Enter your move (rock, paper, scissors):- ");
        playerChoice = scanner.nextLine();

        if (!playerChoice.equals("rock") && !playerChoice.equals("paper") && !playerChoice.equals("scissors")) {

            System.out.println("Invalid Choice...");
            continue;
        }

        computerChoice = choices[random.nextInt(3)];
        System.out.printf("Compurter choice:- %s\n", computerChoice);

        if (playerChoice.equals(computerChoice)) {

            System.out.println("It's a tie");

        }

        else if ((playerChoice.equals("scissors") && computerChoice.equals("paper")) || 
                (playerChoice.equals("rock") && computerChoice.equals("scissors")) || 
                (playerChoice.equals("paper") && computerChoice.equals("rock"))) {

            System.out.println("You win!");
        }

        else {

            System.out.println("You loose!");
        }

        System.out.print("Play again (yes/no):- ");
        playAgain = scanner.nextLine().toLowerCase();

        } while(playAgain.equals("yes"));

        System.out.println("Thanks for playing!");

        scanner.close();

    }
}