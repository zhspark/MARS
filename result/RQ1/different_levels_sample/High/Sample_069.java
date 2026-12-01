import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_213 {
    
		private Method getParametersMethod() throws Exception {
			for (Method z_0 : y_1.getMethods()) {
				if (item_2.isStatic(z_0.getModifiers())) {
					Annotation[] bar_3= z_0.getAnnotations();
					for (Annotation data_4 : bar_3) {
						if (data_4.annotationType() == Parameters.class)
							return z_0;
					}
				}
			}
			throw new Exception("No public static parameters method on class "
					+ getName());


}
