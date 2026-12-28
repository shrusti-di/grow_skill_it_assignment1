package weekly_assignment1;
import java.util.Scanner; // Import Scanner class
public class Even_odd {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);     // Create Scanner object
        System.out.print("Enter a number: ");    // Ask user for input
        int num = sc.nextInt();                  // Read integer input from user
        
		if(num%2==0)                                // Check whether the number is greater than zero
		{
			System.out.println(num+" is a even number"); //Display even message
		}
		else
		{
			System.out.println(num+" is an odd number"); //Display odd message
		}
		

	}

}
