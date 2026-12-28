package weekly_assignment1;

import java.util.Scanner;

public class Largest_3_numbers {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);            // Create Scanner object
        System.out.print("Enter a first number: ");     // Ask user for 1st input
        int num1 = sc.nextInt();                        // Read integer 1st input from user
        
        System.out.print("Enter a second number: ");    // Ask user for 2nd input
        int num2 = sc.nextInt();                        // Read integer 2nd input from user
        
        System.out.print("Enter a third number: ");     // Ask user for 3rd input
        int num3 = sc.nextInt();                        // Read integer 3rd input from user
        
		if((num1>=num2) && (num1>=num3)) // Check whether the number1 is greater than number2 & 3
		{
			System.out.println("Largest number: "+num1); //Display largest number message
		}
		else if((num2>=num1) && (num2>=num3)) // Check whether the number2 is greater than number1 & 3
		{
			System.out.println("Largest number: "+num2); //Display largest number message
		}
		else
		{
			System.out.println("Largest number: "+num3); //Display largest number message
		}

	}

}
