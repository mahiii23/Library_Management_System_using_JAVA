package Project;

public class NoSuchBookException extends RuntimeException {
	
	public String toString()
	{
		return getClass()+" No such books found";
	}
	

}
