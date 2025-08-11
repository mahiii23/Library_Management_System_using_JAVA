package Project;
 
public class InvalidCostException extends RuntimeException{
	public String toString() {
		return getClass()+":You entered invalid Cost";

}
}