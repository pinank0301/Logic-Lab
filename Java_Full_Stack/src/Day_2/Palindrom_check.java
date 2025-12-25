//Palindrome Checker
//
//Topic: Strings & Methods
//Task: Write a method isPalindrome(String s) that checks if a string is a palindrome. Ignore case.
//Example Input: "Madam"
//Expected Output: Palindrome
package Day_2;

public class Palindrom_check {

	public static void main(String[] args) {
		String str = "Madam";
		String rev =  "";
		
		for(int i = str.length() -1; i >= 0; i--)
		{
			rev += str.charAt(i);
		}
		if(str.equalsIgnoreCase(rev))
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not Palidrome");
		}

	}

}
