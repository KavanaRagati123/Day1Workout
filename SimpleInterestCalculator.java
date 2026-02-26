import java.util.Scanner;

public class SimpleInterestCalculator {
    public static void main(String[] args) {
        // Create an object of Scanner class to take input from the user
        Scanner scan = new Scanner(System.in);

        // Declare variables for principal, rate, time, and simple interest
        float principal, rate, time, simpleInterest;

        // Take input from users
        System.out.print("Enter the Principal amount: ");
        principal = scan.nextFloat(); // Store principal amount

        System.out.print("Enter the Rate of interest: ");
        rate = scan.nextFloat(); // Store rate of interest

        System.out.print("Enter the Time period (in years): ");
        time = scan.nextFloat(); // Store time period

        // Close the scanner object
        scan.close();

        // Calculate the simple interest using the formula
        simpleInterest = (principal * rate * time) / 100;

        // Display the result
        System.out.println("The Simple Interest is: " + simpleInterest);
    }
}
