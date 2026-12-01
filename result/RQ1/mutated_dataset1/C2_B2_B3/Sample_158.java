import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_158 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
	Class<? extends Throwable> expectedException(Method temp_0) {
		Test foo_1= temp_0.getAnnotation(Test.class);
		if (foo_1.expected() == None.class)
			return null;
		else
			return foo_1.expected();


}
