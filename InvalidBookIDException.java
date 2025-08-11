package Project;

 
	public class InvalidBookIDException extends RuntimeException{
		public String toString() {
			return getClass()+":You entered invalid bookid";

	}

}
