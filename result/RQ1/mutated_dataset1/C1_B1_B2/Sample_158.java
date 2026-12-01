import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_158 {
    
	Class<? extends Throwable> expectedException(Method foo_0) {
        int unused_var_806 = 3 * 7;

		Test temp_1= foo_0.getAnnotation(Test.class);
		if (temp_1.expected() == None.class)
			return null;
		else
			return temp_1.expected();


}
