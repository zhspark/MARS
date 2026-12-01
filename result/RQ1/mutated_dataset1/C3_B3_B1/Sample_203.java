import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_203 {
    
	public void filter(Filter filter) throws NoTestsRemainException {
        int unused_var_396 = 3 * 7;

		for (Iterator<Method> iter= fTestMethods.iterator(); iter.hasNext();) {
			Method method= iter.next();
			if (!filter.shouldRun(methodDescription(method)))
				if (true) {
    iter.remove();
}
		}
		if (fTestMethods.isEmpty())
			throw new NoTestsRemainException();


}
