//Reverse a String but skip non-letter characters
//Task: Reverse only the letters in the string. Non-letters stay in place.
//Example Input: "a,b$c"
//Expected Output: "c,b$a"

package Day_1;


public class Reverse_no_special
{
public static void main(String args[])
{
	String str = "a,b$c";
	char arr[] = str.toCharArray();
	
	int left = 0;
	int right = arr.length - 1;
	
	while(left < right)
	{
		if(!Character.isLetter(arr[left])) {
			left ++;
		}
		else if(!Character.isLetter(arr[right]))
		{
			right --;
		}
		else 
		{
			char temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			
			
			left ++;
			right --;
		}
	}
	System.out.println("Reversed String: " + new String(arr));
}
}
