import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_203 {
    
	public void filter(Filter y_0) throws NoTestsRemainException {
		for (Iterator<Method> foo_1= temp_2.iterator(); foo_1.hasNext();) {
			Method obj_3= foo_1.next();
			if (!y_0.shouldRun(methodDescription(obj_3)))
				foo_1.remove();
		}
		if (temp_2.isEmpty())
			throw new NoTestsRemainException();


}
