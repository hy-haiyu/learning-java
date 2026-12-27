import java.util.Scanner;

public class searchInArray {
    public static void main(String[] args) {

        // Search In Array

        Scanner scanner = new Scanner(System.in);

        boolean isFound = false;
        String target;
        String[] fruits = {"apple", "mango", "banana", "grapes"};

        System.out.print("Enter the name of fruit to find:- ");
        target = scanner.nextLine();
        
        for(int i = 0 ; i < fruits.length ; i++) {
            if(fruits[i].equals(target)) {
                System.out.printf("Element found at index %d", i);
                isFound = true;
            } 
        }

        if (!isFound) {
            System.out.print("Element not found...");
        }
        
        scanner.close();

    }
}