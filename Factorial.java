import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        
        long factorial = 1;
        int number;

       
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        number = scanner.nextInt();
        scanner.close(); 

        
        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            
            for (int i = 1; i <= number; i++) {
                factorial *= i; 
            }

           
            System.out.println("Factorial of " + number + " is: " + factorial);
        }
    }
}
