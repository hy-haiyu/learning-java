import java.util.Scanner;

public class calculator{
    static Scanner scanner = new Scanner(System.in);
    static double num1, num2, result;
    static int base;
    static boolean flag = true;
    public static void main(String[] args) {
        
        char operator;
        boolean validOperator;
        String choice = "yes";

        System.out.println("------------------");
        System.out.println("Calculator Program");
        System.out.println("------------------");

        do {

            System.out.println("Available operations");
            System.out.println("(+, -, x, / , ^)");
            System.out.println("1 : log with base 10.");
            System.out.println("2 : Square root.");
            System.out.println("3 : Cube root.");
            System.out.println("4: Factorial of a number.");
            System.out.println("5 : Percentage of a number.");
            System.out.println("6 : Sin(X).");
            System.out.println("7 : Cos(X).");
            System.out.println("8 : Tan(X).");
            System.out.println("------------------");
            System.out.print("Enter your opertion:- ");
            operator = scanner.nextLine().charAt(0);

            if (operator == '+' || operator == '-' || operator == 'x' || operator == '/' ) {

                System.out.print("Enter the first number:- ");
                num1 = scanner.nextDouble();
                System.out.print("Enter the second number:- ");
                num2 = scanner.nextDouble();

            }

            switch(operator) {

                case '+' -> System.out.printf("Answer :- %.3f\n", num1 + num2);
                case '-' -> System.out.printf("Answer :- %.3f\n", num1 - num2);
                case 'x' -> System.out.printf("Answer :- %.3f\n", num1 * num2);
                case '/' -> System.out.printf("Answer :- %.3f\n", Divide(num1, num2));
                case '^' -> System.out.printf("Answer :- %.3f\n", Power());
                case '1' -> LogAns();
                case '2' -> System.out.printf("Answer :- %.3f\n", Power());
                case '3' -> System.out.printf("Answer :- %.3f\n", Power());
                case '4' -> System.out.printf("Answer :- %.3f\n", Power());
                case '5' -> System.out.printf("Answer :- %.3f\n", Power());
                case '6' -> System.out.printf("Answer :- %.3f\n", Power());
                case '7' -> System.out.printf("Answer :- %.3f\n", Power());
                case '8' -> System.out.printf("Answer :- %.3f\n", Power());
                default -> System.out.println("nothing");

            }

            scanner.nextLine();
            System.out.print("wanna use again (yes/no):- ");
            choice = scanner.nextLine().toLowerCase();

        } while(choice.equals("yes"));
    }

    static double Divide(double num1, double num2) {
        
        if (num2 == 0) {
            System.out.println("cannot divide by 0");
            return 0;
        } 
        else {

            return num1 / num2;
        }
    }

    static double Power() {
        System.out.print("Enter the number:- ");
        num1 = scanner.nextDouble();

        System.out.print("Enter the power:- ");
        num2 = scanner.nextDouble();
        return Math.pow(num1, num2);
    }

    static void LogAns() {
        System.out.println("1 : log with base 10.");
        System.out.println("2 : custom base log.");
        System.out.println("3 : natural log.");
        System.out.print("Enter you choice:- ");
        num1 = scanner.nextInt();

        if (num1 == 1 || num1 == 2 || num1 == 3) {
            System.out.print("Enter the value:- ");
            num2 = scanner.nextInt();
        } else {
            System.out.println("invalid input...");

        }

        if (num1 == 1) {
            if(num2 <= 0) {
                System.out.println("Not Defined");

            } else {
                System.out.printf("Answer :- %.3f\n", Math.log10(num2));
            }
        }

        else if (num1 == 2) {
            System.out.print("Enter the the base:- ");
            base = scanner.nextInt();
            System.out.printf("Answer :- %.3f\n", Math.log(num2) / Math.log(base));
        }

        else if (num1 == 3) {
            System.out.printf("Answer :- %.3f\n", Math.log(num2));
        }

    }

}