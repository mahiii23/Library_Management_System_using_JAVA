package Project;


public class InvalidAuthorException extends RuntimeException{
	
	public String toString() {
		return getClass()+":You entered invalid Title";

	}

}
