package weekly_assignment1;
import java.util.Scanner; // Import Scanner class
public class Check_number {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);     // Create Scanner object
        System.out.print("Enter a number: ");    // Ask user for input
        int num = sc.nextInt();                  // Read integer input from user
        
		if(num>0)                                // Check whether the number is greater than zero
		{
			System.out.println("The number "+num+" is positive"); //Display positive message
		}
		else if(num<0)                           // Check whether the number is less than zero
		{
			System.out.println("The number "+num+" is negative"); //Display negative message
		}
		else
		{
			System.out.println("The number "+num+" is zero"); //Display zero message
		}
	}

}
