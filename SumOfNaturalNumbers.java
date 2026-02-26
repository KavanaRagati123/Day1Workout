import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n, sum = 0;

       
        System.out.print("Enter a positive integer (n): ");
        n = scanner.nextInt();

        
        for (int i = 1; i <= n; ++i) {
            sum += i; 

        
        System.out.println("The sum of the first " + n + " natural numbers is: " + sum);

        }
        scanner.close();
    }
}
