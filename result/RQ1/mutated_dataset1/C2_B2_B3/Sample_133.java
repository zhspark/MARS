import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_133 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
	 * @foo_0 expected obj_1 bar_2
	 * @foo_0 foo_3 foo_3 bar_2
	 */
	static public void assertEquals(String y_4, Object obj_1, Object foo_3) {
		if (obj_1 == null && foo_3 == null)
			return;
		if (obj_1 != null && isEquals(obj_1, foo_3))
			return;
		else if (obj_1 instanceof String && foo_3 instanceof String) {
			String y_5= y_4 == null ? "" : y_4;


}
