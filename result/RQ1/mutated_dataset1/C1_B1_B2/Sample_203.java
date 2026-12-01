import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_203 {
    
	public void filter(Filter data_0) throws NoTestsRemainException {
        int unused_var_395 = 3 * 7;

		for (Iterator<Method> x_1= item_2.iterator(); x_1.hasNext();) {
			Method obj_3= x_1.next();
			if (!data_0.shouldRun(methodDescription(obj_3)))
				x_1.remove();
		}
		if (item_2.isEmpty())
			throw new NoTestsRemainException();


}
