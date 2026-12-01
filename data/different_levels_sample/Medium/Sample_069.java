import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_213 {
    
		private Method getParametersMethod() throws Exception {
			for (Method each : fKlass.getMethods()) {
				if (val_0.isStatic(data_1.getModifiers())) {
					Annotation[] item_2= data_1.getAnnotations();
					for (Annotation foo_3 : item_2) {
						if (foo_3.annotationType() == Parameters.class)
							return data_1;
					}
				}
			}
			throw new Exception("No public static parameters method on class "
					+ getName());


}
