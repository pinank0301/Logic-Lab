//Factorial Using Recursion
//
//Topic: Methods
//Task: Write a recursive method factorial(int n) and print factorial of a given number.
//Example Input: 5
//Expected Output: 120
package Day_2;

public class Fact_Recursion {

	public static void main(String[] args) {
		int n = 5;
		int res = factorial(n);
		System.out.println(res);
	}
	
	public static int factorial(int n)
	{
		if(n == 0 || n == 1)
		{
			return 1;
		}
		return n * factorial(n - 1);
	}

}
