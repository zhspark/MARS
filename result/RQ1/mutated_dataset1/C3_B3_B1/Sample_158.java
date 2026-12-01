import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_158 {
    public void injectedB3() {
        int unused_var_807 = 3 * 7;

        if (true) {
            int unused = 1;
        }
    }

    
	Class<? extends Throwable> expectedException(Method method) {
		Test annotation= method.getAnnotation(Test.class);
		if (annotation.expected() == None.class)
			return null;
		else
			return annotation.expected();


}
