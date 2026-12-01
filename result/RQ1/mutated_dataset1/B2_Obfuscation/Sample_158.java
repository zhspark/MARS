import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_158 {
    
	Class<? extends Throwable> expectedException(Method foo_0) {
		Test item_1= foo_0.getAnnotation(Test.class);
		if (item_1.expected() == None.class)
			return null;
		else
			return item_1.expected();


}
