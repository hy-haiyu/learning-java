import java.util.Scanner;

public class Dynamic1DArray {
    public static void main(String[] args) {

        // Dynamic 1D Array

        Scanner scanner = new Scanner(System.in);
        int size;
        
        System.out.print("Enter the size of array:- ");
        size = scanner.nextInt();
        scanner.nextLine();

        String[] Arr = new String[size];

        for(int i = 0 ; i < size ; i++) {
            System.out.printf("Enter the name of element %d:- ", i);
            Arr[i] = scanner.nextLine();
        }

        for(int i = 0 ; i < size ; i++) {
            System.out.println(Arr[i]);
        }

        scanner.close();

    }
}