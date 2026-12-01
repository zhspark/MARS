import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_158 {
    
	Class<? extends Throwable> expectedException(Method method) {
        int unused_var_805 = 3 * 7;

		Test annotation= method.getAnnotation(Test.class);
		if (annotation.expected() == None.class)
			return null;
		else
			return annotation.expected();


}
