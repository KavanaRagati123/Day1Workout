import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        // Declare variables for Celsius and Fahrenheit temperatures, using 'double'
        // for decimal point accuracy
        double celsius, fahrenheit;
        
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);
        
        // Prompt the user to enter the temperature in Celsius
        System.out.print("Enter temperature in Celsius: ");
        
        // Read the user input
        celsius = input.nextDouble();
        
        // Apply the conversion formula: F = (C * 9.0/5.0) + 32
        // Using 9.0/5.0 ensures floating-point division
        fahrenheit = (celsius * 9.0/5.0) + 32.0;
        
        // Display the result
        System.out.println(celsius + " degrees Celsius is equal to " + fahrenheit + " degrees Fahrenheit.");
        
        // Close the scanner
        input.close();
    }
}
