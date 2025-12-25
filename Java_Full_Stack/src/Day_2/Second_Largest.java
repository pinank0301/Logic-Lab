//Find Second Largest Number
//
//Topic: Arrays
//Task: Given an array, find the second largest element without sorting.
//Example Input: {10, 25, 7, 30, 15}
//Expected Output: 25
package Day_2;

public class Second_Largest {

	public static void main(String[] args) {
		int nums [] = {10,25,7,30,15};
		int largest, secondLargest;
		
		if(nums[0] > nums[1])
		{
			largest = nums[0];
			secondLargest = nums[1];
		}
		else {
			largest = nums[1];
			secondLargest = nums[0];
		}
		
		for(int i=2; i < nums.length; i++)
		{
			if(nums[i] > largest)
			{				
				secondLargest = largest;
				largest = nums[i];
			}
			else if(nums[i] > secondLargest && nums[i] != largest)
			{
				secondLargest = nums[i];
			}
		}
		System.out.println(secondLargest);

	}

}
