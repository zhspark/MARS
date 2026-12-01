import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_133 {
    
	 * @temp_0 expected item_1 data_2
	 * @temp_0 z_3 z_3 data_2
	 */
	static public void assertEquals(String z_4, Object item_1, Object z_3) {
		if (item_1 == null && z_3 == null)
			return;
		if (item_1 != null && isEquals(item_1, z_3))
			return;
		else if (item_1 instanceof String && z_3 instanceof String) {
			String bar_5= z_4 == null ? "" : z_4;


}
