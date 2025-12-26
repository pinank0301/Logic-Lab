package Day_4;

class Library
{
	private String title, author;
	private boolean issued;
	
	public static int totalBooks = 0;
	
	public Library(String title, String author) {
		this.title = title;
		this.author = author;
		this.issued = false;
		totalBooks++;
	}
	public void issue()
	{
		if(!issued) {
			issued = true;
			System.out.println("Book issued: " + title + " " + author);
		}
		else
		{
			System.out.println("Book already issued: " + title + " " + author);
		}
	}
	public void returnBook()
	{
		if(issued)
		{
			issued = false;
			System.out.println("Book returned: " + title + " " + author);
		}
		else
		{
			System.out.println("Book not returned: " + title + " " + author);
		}
	}
	public boolean isIssued() {
		return issued;
	}
	public int  getBooks()
	{
		return totalBooks;
	}
}
public class Lib {

	public static void main(String[] args) {
		Library b = new Library("1984", "Orwell");
		b.issue();
		b.issue();     
		b.returnBook();
		System.out.println(b.getBooks());
	}

}
