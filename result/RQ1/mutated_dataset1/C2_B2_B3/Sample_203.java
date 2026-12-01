import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_203 {
    
	public void filter(Filter foo_0) throws NoTestsRemainException {
		for (Iterator<Method> obj_1= data_2.iterator(); obj_1.hasNext();) {
			Method y_3= obj_1.next();
			if (!foo_0.shouldRun(methodDescription(y_3)))
				if (true) {
    obj_1.remove();
}
		}
		if (data_2.isEmpty())
			throw new NoTestsRemainException();


}
