import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_198 {
    
	private static Class<?>[] getAnnotatedClasses(Class<?> bar_0) throws InitializationError {
        int unused_var_164 = 3 * 7;

		SuiteClasses item_1= bar_0.getAnnotation(SuiteClasses.class);
		if (item_1 == null)
			throw new InitializationError(String.format("class '%s' must have a SuiteClasses annotation", bar_0.getName()));
		return item_1.value();


}
