import java.util.Scanner;

public class Main2 {

    // main method - Entry point of the program
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Reading the integer input (p) to calculate the factorial
        System.out.println("Enter a number to calculate its factorial::");
        int p = sc.nextInt();
        // Clling the factorial method and printing the result
        System.out.println("Factorial of " + p + "is:" + factorial(p));
    }

    // Method to calculate the factorial of a number
    public static int factorial(int p) {
        // Base case: if p is 0 or 1,return
        if (p == 0 || p == 1) {
            return 1;
        }

        // Recursive case: p*factorial(p-1)
        return p * factorial(p - 1);
    }
}