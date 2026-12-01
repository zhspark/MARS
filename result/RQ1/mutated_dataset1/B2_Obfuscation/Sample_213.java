import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_213 {
    
		private Method getParametersMethod() throws Exception {
			for (Method data_0 : y_1.getMethods()) {
				if (val_2.isStatic(data_0.getModifiers())) {
					Annotation[] foo_3= data_0.getAnnotations();
					for (Annotation item_4 : foo_3) {
						if (item_4.annotationType() == Parameters.class)
							return data_0;
					}
				}
			}
			throw new Exception("No public static parameters method on class "
					+ getName());


}
