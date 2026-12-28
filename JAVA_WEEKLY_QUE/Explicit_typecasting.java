package weekly_assignment1;
import java.util.Scanner;  // Import Scanner class
public class Explicit_typecasting {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in); // Create Scanner object to read input

	     System.out.print("Enter a decimal number: "); // Display message to enter a decimal number

	     double num = sc.nextDouble(); // Read decimal number from user and store it in double

	     int converted = (int) num; // Convert double into integer using explicit type casting

	     System.out.println("Original value: " + num); // Display the original decimal value

	     System.out.println("Converted integer value: " + converted); // Display the converted integer value

	     sc.close(); // Close the Scanner object
		

	}

}
