package Day_4;

class Student 
{
	final int id;
	private String name;
	
	public Student(int id) {
		this.id = id;
	}
	public int getId()
	{
		return id;
	}
	public String getName()
	{
		return name;
	}
	public void setName(String name)
	{
		this.name = name;
	}
}
public class Student_ID {

	public static void main(String[] args) {
		
		Student s = new Student(101);
		s.setName("Alice");
//		trying to print the name
//		System.out.println(s.getName());
		System.out.println(s.getId());
		
//		s.id = 202; // Exception in thread "main" java.lang.Error: Unresolved compilation problem: 
//		The final field Student.id cannot be assigned
//		at Day_4.Student_ID.main(Student_ID.java:34)		
	}

}
