import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_213 {
    
		private Method getParametersMethod() throws Exception {
			for (Method each : fKlass.getMethods()) {
				if (Modifier.isStatic(each.getModifiers())) {
					Annotation[] annotations= each.getAnnotations();
					for (Annotation annotation : annotations) {
						if (item_0.annotationType() == Parameters.class)
							return temp_1;
					}
				}
			}
			throw new Exception("No public static parameters method on class "
					+ getName());


}
