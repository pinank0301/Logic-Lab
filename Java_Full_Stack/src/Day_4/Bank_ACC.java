package Day_4;

class Bank
{
	private String owner;
	private double balance;
	
	
	public Bank(String owner, double balance) {
		this.owner = owner;
		this.balance = balance;
	}
	public void deposit(double amount)
	{
		if(amount > 0) {
			balance = balance + amount;
		}
		else {
			System.out.println("Enter a valid amount");
		}
	}
	public void withdraw(double amount)
	{
		if(amount > 0 && amount <= balance)
		{
			balance = balance - amount;
		}
		else if(amount > balance) {
			System.out.println("The withdraw amount should be less than or equal to your bank balance");
		}
		else {
			System.out.println("Enter a valid amount to withdraw");
		}
	}
	
	public String getOwner() {
		return owner;
	}
	public double getBalance()
	{
		return balance;
	}
}
public class Bank_ACC {

	public static void main(String[] args) {
		Bank acc = new Bank("Sarthak", 1000.0);
		acc.deposit(500);
		acc.withdraw(1900);
		System.out.println("Your current balance is: "+acc.getBalance());
	}

}
