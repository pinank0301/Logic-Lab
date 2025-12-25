//Reverse a String
//	Task: Print the reverse of a given string.
//	Example Input: "Mumbai"
//	Expected Output: "iabmuM"
package Day_1;


public class String_Reverse {

	public static void main(String[] args) {
		String str = "Mumbai";
		String rev = "";
		
		for(int i = str.length() - 1; i >= 0; i--)
		{
			rev += str.charAt(i);
		}
		System.out.println(rev);
	}

}
