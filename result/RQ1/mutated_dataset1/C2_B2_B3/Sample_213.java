import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_213 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
		private Method getParametersMethod() throws Exception {
			for (Method bar_0 : bar_1.getMethods()) {
				if (bar_2.isStatic(bar_0.getModifiers())) {
					Annotation[] temp_3= bar_0.getAnnotations();
					for (Annotation obj_4 : temp_3) {
						if (obj_4.annotationType() == Parameters.class)
							return bar_0;
					}
				}
			}
			throw new Exception("No public static parameters method on class "
					+ getName());


}
