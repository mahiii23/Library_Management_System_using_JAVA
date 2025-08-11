 package Project;
 import java.util.Scanner;
 public class MainClass
   {
    public static void main(String[] args)
     {
       Scanner sc=new Scanner(System.in);
        Library l=new Library();
         boolean start=true;
       while(start)
    {
	  System.out.println("Click on ----\n 1.To Add a book \n 2.For Book details \n 3.To Search by id \n 4.To Search by author \n 5.To Update  \n 6.Remove \n 7.Exit");
	  int choice=sc.nextInt();
	  switch(choice)
	{
	case 1:
	{
		System.out.println("enter the book title:");
		String BookTitle=sc.next();
		System.out.println("enter the Author");
		String Author =sc.next();
		System.out.println("enter the id");
		int id=sc.nextInt();
		System.out.println("enter the cost");
		int cost =sc.nextInt();
		System.out.println("enter the no of pages");
		int noOfPAges =sc.nextInt();
		
		l.addBook(new Book(BookTitle, Author, id, cost, noOfPAges));
	}
	break;
	case 2:
	{
		l.showBook();
	}
	break;
	case 3:{
		System.out.println("Enter BookID:");
		while(true){
			
		try
		{
			int id=sc.nextInt();
			l.searchBook(id);
		}
		catch(InvalidBookIDException e) {
			System.out.println("Enter valid BookID:");
			
		}
		break;
	}
	}
	
	case 4:
	{
		System.out.println("Enter author name");
		
		
		while(true){
			
			try
			{
				String author=sc.next();
				l.searchBookByAuthor(author);
			}
			catch(InvalidAuthorException e) {
				System.out.println("Enter valid AuthorName:");
				
			}
			break;
		}
	}
	case 5:
	{
		System.out.println("Enter the title");
		String title = sc.next();
		System.out.println("Enter the newcost");
		while(true) {
			try {
				int newCost = sc.nextInt();
				l.updateBookCost(title,newCost);
			}
			catch(InvalidCostException e) {
				System.out.println("Enter valid Cost");
			}
			break;
		}
	}
	break;
	case 6:
	{
		System.out.println("Enter the book id");
		while(true){
			
			try
			{
				int id=sc.nextInt();
				l.searchBook(id);
			}
			catch(InvalidBookIDException e) {
				System.out.println("Enter valid BookID:");
				
			}
			break;
	}
}
	case 7:
	{
		System.out.println("ThankYou.....");
	}
	break;
	default :
	{
	System.out.println("invalid choice");	
	 }
   }
  }
 }
}