import java.util.Scanner;

public class RemainderCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the dividend (the number to be divided): ");
        int dividend = scanner.nextInt();

        System.out.print("Enter the divisor (the number to divide by): ");
        int divisor = scanner.nextInt();
        
        // Check if the divisor is zero to prevent an error
        if (divisor == 0) {
            System.out.println("Error: Divisor cannot be zero.");
        } else {
            // Calculate the remainder using the modulo operator
            int remainder = dividend % divisor;
            System.out.println("The remainder is: " + remainder);
        }

        scanner.close();
    }
}
