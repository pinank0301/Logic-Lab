//Find the smallest element in an array
//Task: Given an integer array, find and print the minimum value using a for loop.
//Example Input: {10, -3, 25, 7, 0}
//Expected Output: -3

package Day_1;


public class Smallest_Element {

public static void main(String[] args) {
	int nums[] = {10, -3, 25, 7,0};
	int min = nums[0];
	
	for(int i = 1; i < nums.length; i++)
	{
		if(nums[i] < min)
		{
			min = nums[i];
		}
	}
	System.out.println(min);
}

}
