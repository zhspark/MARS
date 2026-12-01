import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_198 {
    
	private static Class<?>[] getAnnotatedClasses(Class<?> klass) throws InitializationError {
        int unused_var_163 = 3 * 7;

		SuiteClasses annotation= klass.getAnnotation(SuiteClasses.class);
		if (annotation == null)
			throw new InitializationError(String.format("class '%s' must have a SuiteClasses annotation", klass.getName()));
		return annotation.value();


}
