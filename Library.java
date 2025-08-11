package Project;
import java.util.ArrayList;
import java.util.Iterator;
public class Library
{
	private Book b;
	private ArrayList<Book> book=new ArrayList<Book>();
	//Add Book
	public void addBook(Book b)
	{
		book.add(b);
		System.out.println("book id added");
	}
	public void showBook()
	{
		if(book.isEmpty())
		{
			throw new NoSuchBookException();
		}
		else {
			for(Book b:book)
			{
				 b.display();
			}
		}
	}
	public void searchBook(int bookId)
	{ 
		boolean isfound=false;
		if(book.isEmpty())
		{
//		System.out.println("no book is added yet");

			throw new NoSuchBookException();
		}
		else {
			for(Book b:book)
			{
				
				if(b.getBookId()==bookId)
				{
					System.out.println("book you are searching for:"+b.getBookTitle());
					isfound=true;
				}
			}
		}
		if(isfound!=true)
		{
			 InvalidBookIDException e=new  InvalidBookIDException();
			 throw e;
		}
	}
	public void searchBookByAuthor(String Author)
	{
		boolean isfound=false;
		if(book.isEmpty())
		{
//			System.out.println("no books are added yet");

			throw new NoSuchBookException();
		}
		else
		{
			for(Book b:book)
			{
				if(b.getBookAuthor().equalsIgnoreCase(Author))
				{
					System.out.println("Book found:"+b.getBookTitle());
					isfound=true;
				}
			}
		}
		if(isfound==false)
		{
			InvalidAuthorException e=new InvalidAuthorException();
			throw e;
		}
	}
	public void updateBookCost(String title ,int newCost)
	{
		boolean isfound=false;
		if(book.isEmpty())
		{
//			System.out.println("no books added yet");

			throw new NoSuchBookException();
		}
		else
		{
			for(Book b:book)
			{
				if(b.getBookTitle().equalsIgnoreCase(title))
				{
					b.setBookCost(newCost);
					System.out.println("Book Cost is Updated.....");
					isfound=true;
				}
			}
		}
		if(isfound!=true)
		{
			InvalidCostException e=new InvalidCostException();
			throw e;
		}
	}
	

	public void removeBook(int BookId)
	{
		boolean isfound=false;
		if(book.isEmpty())
	{
//			System.out.println("no books added yet");

			throw new NoSuchBookException();
		}
		else
		{
			Iterator<Book> itr=book.iterator();
			while(itr.hasNext())
			{
				Book b= itr.next();
				if(b.getBookId()==BookId)
				{
				    itr.remove();
				    System.out.println("Book removed...");
				    isfound=true;
				}
			}
		}
		if(isfound!=true)
		{
			 InvalidBookIDException e =new  InvalidBookIDException();
			 throw e;
		}
	}

}