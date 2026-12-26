import java.util.Scanner;

public class CompoundIntrestCalculator {
    public static void main(String[] args) {

        // Compound Intrest Calculator

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the principal amount:- ");
        double principal = scanner.nextDouble();

        System.out.print("Enter the intrest rate (in %):- ");
        double rate = scanner.nextDouble() / 100;

        System.out.print("Enter the no. of times compounded per year:- ");
        int timesCompounded = scanner.nextInt();

        System.out.print("Enter the no. of years:- ");
        int years = scanner.nextInt();

        double finalAmount = principal * Math.pow((1 + rate / timesCompounded), timesCompounded * years);

        System.out.printf("The amount after %d years is %.2f", years, finalAmount);

        scanner.close();
    }
}