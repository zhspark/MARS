import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_213 {
    public void injectedB3() {
        int unused_var_210 = 3 * 7;

        if (true) {
            int unused = 1;
        }
    }

    
		private Method getParametersMethod() throws Exception {
			for (Method each : fKlass.getMethods()) {
				if (Modifier.isStatic(each.getModifiers())) {
					Annotation[] annotations= each.getAnnotations();
					for (Annotation annotation : annotations) {
						if (annotation.annotationType() == Parameters.class)
							return each;
					}
				}
			}
			throw new Exception("No public static parameters method on class "
					+ getName());


}
