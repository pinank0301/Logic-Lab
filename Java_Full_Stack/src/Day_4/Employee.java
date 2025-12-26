package Day_4;


class Emp
{
	private String name;
	private double salary;
	
	public void setName(String name)
	{
		if(name == null || name.trim().isEmpty()) {
			System.out.println("Ivalid name");
		}
		else
		{
			this.name = name;
			System.out.println("Your name is: " + name);
		}
	}
	public void setSalary(double s)
	{
		if(s < 10000 || s > 50000) {
			System.out.println("Ivalid salary");
		}
		else
		{
			this.salary = s;
			System.out.println("Salary is: " + salary);
		}
	}
	
	public void raise(double percent)
	{
		if(percent < 0 || percent > 100)
		{
			System.out.println("Ivalid raise");
			return;
		}
		else
		{
			salary += salary * percent / 100;
			System.out.println("Raised salary is: " + salary);
		}
	}
}
public class Employee {

	public static void main(String[] args) {
		Emp e = new Emp();
		e.setName("Pinank");
		e.setSalary(30000);
		e.raise(10);

	}

}
