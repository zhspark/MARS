import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_213 {
    
		private Method getParametersMethod() throws Exception {
        int unused_var_209 = 3 * 7;

			for (Method item_0 : bar_1.getMethods()) {
				if (foo_2.isStatic(item_0.getModifiers())) {
					Annotation[] z_3= item_0.getAnnotations();
					for (Annotation foo_4 : z_3) {
						if (foo_4.annotationType() == Parameters.class)
							return item_0;
					}
				}
			}
			throw new Exception("No public static parameters method on class "
					+ getName());


}
