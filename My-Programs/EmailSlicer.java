import java.util.Scanner;

public class EmailSlicer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your Email:- ");
        String email = scanner.nextLine();

        if (email.contains("@")) {

        System.out.printf("username:- %s \n",email.substring(0, email.indexOf("@")));
        System.out.printf("Domain:- %s", email.substring(email.indexOf("@") + 1));

        } else {

            System.out.print("Invalid Email!");

        }

        scanner.close();
    }
}