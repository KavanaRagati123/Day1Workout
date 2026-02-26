import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        int sum = 0;
        int originalNumber = number; // Store the original number for the output

        // Use Math.abs() to handle negative inputs correctly
        number = Math.abs(number);

        while (number != 0) {
            int digit = number % 10;   // Extract the last digit using the modulus operator (%)
            sum = sum + digit;         // Add the extracted digit to the sum
            number = number / 10;      // Remove the last digit by dividing by 10 (integer division)
        }

        System.out.println("The sum of the digits of " + originalNumber + " is: " + sum);
        scanner.close(); // Close the scanner to prevent resource leaks
    }
}
