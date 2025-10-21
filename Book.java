public class Book{
	String isbn;
	String bookTitle;
	String authorName;
	double price;
	int availableQuantity;
	public Book()
	{
		
	}
	public Book(String isbn,String bookTitle,String authorName,double price,int availableQuantity);
	{
		System.out.println("pera Book");
		this.isbn = isbn;
		this.bookTitle = bookTitle;
		this.authorName = authorName;
		this.price= price;
		this.availableQuantity = availableQuantity;		
	}
	public void Set_isbn(String isbn)
	{
		this.isbn = isbn;
	}
	public void Set_bookTitle(String bookTitle)
	{
		this.bookTitle = bookTitle;
	}
	public void Set_authorName(String authorName)
	{
		this.authorName = authorName;
	}
	public void Set_price(double price)
	{
		this.price = price;
	}
	public void Set_availableQuantity(int availableQuantity)
	{
	this.availableQuantity = availableQuantity;	
	}
public String get_Isbn( )
{return isbn;}
public String get_bookTitle( )
{return bookTitle;}
public String get_authorName( )
{return authorName;}
public double get_price( )
{return price;}
public int get_availableQuantity( )
{return availableQuantity;}
public void addQuantity(int amount)
{
	availableQuantity = availableQuantity + amount;
	System.out.println("availableQuantity is = "+availableQuantity);
}
public void sellQuantity(int amount)
{
availableQuantity = availableQuantity - amount;
System.out.println("availableQuantity is = "+availableQuantity);	
}
public void show_Details()
{
	System.out.println("isbn is = "+isbn);
	System.out.println("bookTitle is = "+bookTitle);
	System.out.println("authorName is = "+authorName);
	System.out.println("price is = "+price);
	System.out.println("availableQuantity is = "+availableQuantity);
}
}
