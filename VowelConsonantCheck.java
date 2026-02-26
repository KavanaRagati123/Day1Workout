import java.util.Scanner;

public class VowelConsonantCheck {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a character: ");
        // Read the input character
        char ch = scanner.next().charAt(0);

        // Close the scanner after use
        scanner.close();

        // Check if the character is an alphabet using the isAlphabetic method
        if (Character.isAlphabetic(ch)) {
            // Convert to lowercase to check both cases simultaneously
            char lowerCaseCh = Character.toLowerCase(ch);

            if (lowerCaseCh == 'a' || lowerCaseCh == 'e' || lowerCaseCh == 'i' || lowerCaseCh == 'o' || lowerCaseCh == 'u') {
                System.out.println(ch + " is a vowel.");
            } else {
                System.out.println(ch + " is a consonant.");
            }
        } else {
            System.out.println(ch + " is not an alphabet. It might be a digit, symbol, or other non-alphabetic character.");
        }
    }
}
