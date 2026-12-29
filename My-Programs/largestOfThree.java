import java.util.Scanner;

public class largestOfThree {
    public static void main(String[] args) {

        // Largest of three numbers program

        Scanner scanner = new Scanner(System.in);
        int num1, num2, num3;
        String choice = "yes";

        do {

        System.out.print("Enter the first number :- ");
        num1 = scanner.nextInt();
        System.out.print("Enter the first number :- ");
        num2 = scanner.nextInt();
        System.out.print("Enter the first number :- ");
        num3 = scanner.nextInt();
        scanner.nextLine();

        if ((num1 > num2) && (num1 > num3)) {
            System.out.printf("%d is greater than %d and %d\n", num1, num2, num3);

        } else if ((num2 > num1) && (num2 > num3)) {
            System.out.printf("%d is greater than %d and %d\n", num2, num1, num3);
        } else {
            System.out.printf("%d is greater than %d and %d\n", num3, num2, num1);
        }

        System.out.print("Wanna check again (yes/no):- ");
        choice = scanner.nextLine();

        } while(choice.equals("yes"));

        System.out.println("Thank You...");

        scanner.close();

    }
}