//Sum of Even and Odd Numbers Separately
//
//Topic: Loops & Control Flow
//Task: Read n numbers and print sum of even numbers and sum of odd numbers separately.
//Example Input: 5 numbers: 2 3 4 5 6
//Expected Output:
//Sum of Even = 12
//Sum of Odd = 8
package Day_2;

public class Even_Odd {
	public static void main(String args[])
	{
		int nums [] = {2,3,4,5,6};
		int even = 0;
		int odd = 0;
		
		for(int i=0; i < nums.length; i++)
		{
			if(nums[i] % 2 == 0)
			{
				even += nums[i];
			}
			else {
				odd += nums[i];
			}
		}
		System.out.println("The sum of even numbers is: " + even);
		System.out.println("The sum of odd numbers is: " + odd);
	}
}
