import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_198 {
    public void injectedB3() {
        int unused_var_165 = 3 * 7;

        if (true) {
            int unused = 1;
        }
    }

    
	private static Class<?>[] getAnnotatedClasses(Class<?> klass) throws InitializationError {
		SuiteClasses annotation= klass.getAnnotation(SuiteClasses.class);
		if (annotation == null)
			throw new InitializationError(String.format("class '%s' must have a SuiteClasses annotation", klass.getName()));
		return annotation.value();


}
