import java.util.Scanner;

public class Dynamic2DArray {
    public static void main(String[] args) {

        // Dynamic 2D Array 

        Scanner scanner = new Scanner(System.in);
        int rows, columns;

        System.out.print("enter the rows:- ");
        rows = scanner.nextInt();

        System.out.print("enter the columns:- ");
        columns = scanner.nextInt();

        int[][] arr = new int[rows][columns];

        for (int i = 0 ; i < rows ; i++) {
            for(int j = 0 ; j < columns ; j++) {
                System.out.printf("Enter the element of row %d & column %d:- ", i, j);
                arr[i][j] = scanner.nextInt();
            }
        }

                for (int i = 0 ; i < rows ; i++) {
            for(int j = 0 ; j < columns ; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }

    }
}