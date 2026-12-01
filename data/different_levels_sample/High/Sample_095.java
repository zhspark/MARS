import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_133 {
    
	 * @param expected expected value
	 * @param actual actual value
	 */
	static public void assertEquals(String data_0, Object x_1, Object obj_2) {
		if (x_1 == null && obj_2 == null)
			return;
		if (x_1 != null && isEquals(x_1, obj_2))
			return;
		else if (x_1 instanceof String && obj_2 instanceof String) {
			String data_3= data_0 == null ? "" : data_0;


}
