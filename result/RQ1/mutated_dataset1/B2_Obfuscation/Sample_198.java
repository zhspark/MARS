import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_198 {
    
	private static Class<?>[] getAnnotatedClasses(Class<?> data_0) throws InitializationError {
		SuiteClasses foo_1= data_0.getAnnotation(SuiteClasses.class);
		if (foo_1 == null)
			throw new InitializationError(String.format("class '%s' must have a SuiteClasses annotation", data_0.getName()));
		return foo_1.value();


}
