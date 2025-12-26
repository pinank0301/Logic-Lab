package Day_4;
class IDGenerator
{
	private static int next = 1000;
	public static int nextId() {
		return next++;
	}
	
}
class User
{
	final int id;
	private String name;
	
	public User(String name)
	{
		this.id = IDGenerator.nextId();
		this.name = name;
	}
	public int getId()
	{
		return id;
	}
	public String getName()
	{
		return name;
	}
}
public class ID {

	public static void main(String[] args) {
		User u1 = new User("A");
		User u2 = new User("B");
		System.out.println(u1.getId());
		System.out.println(u2.getId());
		

	}

}
