import java.util.Scanner;

public class AreaOfRecangle {
    public static void main(String[] args) {

        //Area Of Rectangle
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the Length:- ");
        float Length = scanner.nextFloat();

        System.out.print("Enter the Breadth:- ");
        float Breadth = scanner.nextFloat();

        System.out.print("Area is:- " + (Length * Breadth));

        scanner.close();
    }
}