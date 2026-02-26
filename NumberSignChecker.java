import java.util.Scanner; // Import the Scanner class to read input

public class NumberSignChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input a number: ");
        double number = input.nextDouble(); // Read the number from the user

        // Check the conditions using if-else if-else statements
        if (number > 0) {
            System.out.println(number + " is a positive number.");
        } else if (number < 0) {
            System.out.println(number + " is a negative number.");
        } else {
            System.out.println(number + " is 0.");
        }

        input.close(); // Close the scanner
    }
}
