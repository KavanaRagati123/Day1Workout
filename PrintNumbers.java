import java.util.Scanner;
public class PrintNumbers {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer (n): ");
        
        
        int n = scanner.nextInt();

     
        if (n <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {
            System.out.println("Numbers from 1 to " + n + ":");
         
            for (int i = 1; i <= n; i++) {
                System.out.println(i);
            }
        }
        
        
        scanner.close();
    }
}

    

