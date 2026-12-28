package weekly_assignment1;
import java.util.Scanner; // Import Scanner class to get input from user
public class Uppercase_Lowercase {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); // Create Scanner object

        System.out.print("Enter a character: "); // Ask user to enter a character

        char ch = sc.next().charAt(0); // Read a single character from user

        if (ch >= 65 && ch <= 90) { // Check ASCII range 65-90 (A-Z)

            System.out.println(ch + " is an uppercase letter."); // Display uppercase message

        } else if (ch >= 97 && ch <= 122) { // Check ASCII range 97-122 (a-z)

            System.out.println(ch + " is a lowercase letter."); // Display lowercase message

        } else { // If character is not in either alphabet range

            System.out.println(ch + " is not an English alphabet."); // Display appropriate message

        }

        sc.close(); // Close Scanner object

	}

}
