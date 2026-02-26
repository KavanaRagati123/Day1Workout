import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
       
        int number;
       
        int reversedNumber = 0;

        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer to reverse: ");
        number = scanner.nextInt();
        scanner.close();

       
        int originalNumber = number;

        
        while (number != 0) {
          
            int digit = number % 10;

            
            reversedNumber = reversedNumber * 10 + digit;

            
            number /= 10;
        }


        System.out.println("The original number is: " + originalNumber);
        System.out.println("The reversed number is: " + reversedNumber);
    }
}
