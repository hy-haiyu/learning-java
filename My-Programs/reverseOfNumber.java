import java.util.Scanner;

public class reverseOfNumber{
    public static void main(String[] args) {

        // reversing a number

        Scanner scanner = new Scanner(System.in);
        String choice = "yes";

        do {

        System.out.print("enter the value:- ");
        int num = scanner.nextInt();
        scanner.nextLine();
        
        int rev = 0;
        while(num != 0) {
            rev = rev * 10 + (num % 10);
            num /= 10;

        }

        System.out.printf("reversed number:- %d\n", rev);

        System.out.print("wanna reverse more (yes/no):- ");
        choice = scanner.nextLine().toLowerCase();


        } while(choice.equals("yes"));

        System.out.println("thank you...");

        scanner.close();

    }
}