import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_198 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
	private static Class<?>[] getAnnotatedClasses(Class<?> item_0) throws InitializationError {
		SuiteClasses val_1= item_0.getAnnotation(SuiteClasses.class);
		if (val_1 == null)
			throw new InitializationError(String.format("class '%s' must have a SuiteClasses annotation", item_0.getName()));
		return val_1.value();


}
