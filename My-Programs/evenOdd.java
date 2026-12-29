import java.util.Scanner;

public class evenOdd {
    public static void main(String[] args) {

        // Even and Odd number check program

        Scanner scanner = new Scanner(System.in);
        int number;
        String choice = "yes";

        do {

        System.out.print("Enter the number:- ");
        number = scanner.nextInt();
        scanner.nextLine();

        if(number % 2 == 0) {
            System.out.println((number + " is Even"));
        } else {
            System.out.println(number + " is Odd");
        }

        System.out.print("Wanna check more (yes/no):- ");
        choice = scanner.nextLine().toLowerCase();

        } while (choice.equals("yes"));

        System.out.println("Thank you...");

        scanner.close();
    } 
}