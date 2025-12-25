//Temperature Converter
//
//Topic: Variables & Operators
//Task: Convert temperature from Celsius to Fahrenheit and vice versa. Ask the user which conversion they want.
//Example Input:
//Choice: CtoF
//Value: 37
//
//Expected Output:
//Fahrenheit = 98.6
package Day_2;
import java.util.Scanner;
public class Temp_Conv {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the choice CtoF of FtoC: ");
		String choice = sc.next();
		
		
		System.out.print("Enter the value: ");
		double value = sc.nextDouble();
		
		if(choice.equalsIgnoreCase("CtoF")) {
			double fahrenheit = (value * 9/5) + 32;
			System.out.println("Fahrenheit = " + fahrenheit);
		}
		else if(choice.equalsIgnoreCase("FtoC")) {
			double celsius = (value - 32) * 5/9;
			System.out.print("Celsius = " + celsius);
		}
		else {
			System.out.print("Invalid choice");
		}
		sc.close();

	}

}
