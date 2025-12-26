package Day_4;
class Account
{
	private final String digits;
	
	public Account(String s)
	{
		if(isValid(s))
		{
			this.digits = s;
		}
		else
		{
			this.digits = "000000000000";
//			System.out.println("Invalid acc nnumber");
		}
	
	}
	public static boolean isValid(String s)
	{
		if(s == null || s.length() != 12)
		{
			return false;
		}
		else
		{
			return true;
		}
	}
	public String getDigits()
	{
		return digits;
	}
}
public class Acc {

	public static void main(String[] args) {
		   	Account a = new Account("123456789012");
	        Account b = new Account("ABC");

	        System.out.println(a.getDigits()); 
	        System.out.println(b.getDigits()); 

	}

}
