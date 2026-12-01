import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_168 {   
       
	/**   
	 * Constructs a comparison failure.   
	 * @param message the identifying message or null   
	 * @param expected the expected string value   
	 * @param actual the actual string value   
	 */   
	public ComparisonFailure (String message, String expected, String actual) {   
		super (message);   
		fExpected= expected;   
		fActual= actual;   
   
   
}   
   


