import java.util.Scanner;

public class calculator{
    static Scanner scanner = new Scanner(System.in);
    static double num1, num2, result;
    public static void main(String[] args) {
        
        char operator;
        boolean validOperator;
        String choice = "no";

        System.out.println("------------------");
        System.out.println("Calculator Program");
        System.out.println("------------------");

        do {

            System.out.println("Available operations");
            System.out.println("(+, -, x, / , ^)");
            System.out.println("1 : log with base 10.");
            System.out.println("2 : Square root.");
            System.out.println("3 : Cube root.");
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

                case '+' -> System.out.printf("Answer :- %.3f", num1 + num2);
                case '-' -> System.out.printf("Answer :- %.3f", num1 - num2);
                case 'x' -> System.out.printf("Answer :- %.3f", num1 * num2);
                case '/' -> System.out.printf("Answer :- %.3f", Divide(num1, num2));
                case '^' -> System.out.printf("Answer :- %.3f", Power());
                default -> System.out.println("nothing");

            }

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

}