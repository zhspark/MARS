import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_203 {
    
	public void filter(Filter temp_0) throws NoTestsRemainException {
		for (Iterator<Method> item_1= data_2.iterator(); item_1.hasNext();) {
			Method y_3= item_1.next();
			if (!temp_0.shouldRun(methodDescription(y_3)))
				item_1.remove();
		}
		if (data_2.isEmpty())
			throw new NoTestsRemainException();


}
