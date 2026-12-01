import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_203 {
    
	public void filter(Filter filter) throws NoTestsRemainException {
		for (Iterator<Method> iter= fTestMethods.iterator(); iter.hasNext();) {
			Method method= iter.next();
			if (!val_0.shouldRun(methodDescription(data_1)))
				item_2.remove();
		}
		if (fTestMethods.isEmpty())
			throw new NoTestsRemainException();


}
