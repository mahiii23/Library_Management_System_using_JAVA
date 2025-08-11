package Project;

import java.io.Serializable;

public class Book implements Serializable {

	private String  BookTitle;
	private String BookAuthor;
	private int BookId;
	private int BookCost;
	private int NoOfPages;
	public Book()
	{
		
	}
	public Book(String bookTitle, String bookAuthor, int bookId, int bookCost, int noOfPages) {
		super();
		BookTitle = bookTitle;
		BookAuthor = bookAuthor;
		BookId = bookId;
		BookCost = bookCost;
		NoOfPages = noOfPages;
	}
	public String getBookTitle() {
		return BookTitle;
	}
	public void setBookTitle(String bookTitle) {
		BookTitle = bookTitle;
	}
	public String getBookAuthor() {
		return BookAuthor;
	}
	
	public int getBookId() {
		return BookId;
	}
	
	public int getBookCost() {
		return BookCost;
	}
	public void setBookCost(int bookCost) {
		BookCost = bookCost;
	}
	public int getNoOfPages() {
		return NoOfPages;
	}
	public void setNoOfPages(int noOfPages) {
		NoOfPages = noOfPages;
	}

	public void display()
	{
		System.out.println("Book title:"+getBookTitle());
		System.out.println("Book Id:"+getBookId());
		System.out.println("BookAuthor:"+getBookAuthor());
		System.out.println("No of pages:"+getNoOfPages());
		System.out.println("Book cost:"+getBookCost());
	}
	@Override
	public String toString() {
		return "Book [BookTitle=" + BookTitle + ", BookAuthor=" + BookAuthor + ", BookId=" + BookId + ", BookCost="
				+ BookCost + ", NoOfPages=" + NoOfPages + "]";
	}
	
}