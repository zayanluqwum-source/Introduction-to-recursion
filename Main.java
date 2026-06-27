import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {
        // Create a Scanner object to read input from the user
        Scanner sc = new Scanner(System.in);

        // prompt the user to enter a number (p)
        System.out.print("Enter a number:");
        int p = sc.nextInt();

        // Call the method to print numbeers decreasing from p to 1
        printDecreasing(p);

    }

    // Method to print decreasing numbers from p to 1
    public static void printDecreasing(int p) {
        // Base case: if nis 0,return(stop recursion)
        if (p == 0)
            return;

        // Print the current value of p
        System.out.println(p);

        // Recursive call to print the next smaller number
        printDecreasing(p - 1);

    }
}