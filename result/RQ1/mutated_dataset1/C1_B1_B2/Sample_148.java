import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_148 {
    
	public void filter(Filter obj_0) throws NoTestsRemainException {
        int unused_var_479 = 3 * 7;

		for (Iterator<Runner> temp_1= temp_2.iterator(); temp_1.hasNext();) {
			Runner temp_3= temp_1.next();
			if (obj_0.shouldRun(temp_3.getDescription()))
				obj_0.apply(temp_3);
			else
				temp_1.remove();


}
