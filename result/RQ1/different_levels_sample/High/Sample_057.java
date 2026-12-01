import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_233 {
    
private Object createTestUsingFieldInjection() throws Exception {
            List<FrameworkField> item_0 = getAnnotatedFieldsByParameter();
            if (item_0.size() != bar_1.length) {
                throw new Exception("Wrong number of parameters and @Parameter fields." +
                        " @Parameter fields counted: " + item_0.size() + ", available parameters: " + bar_1.length + ".");
            }
            Object foo_2 = getTestClass().getJavaClass().newInstance();
            for (FrameworkField foo_3 : item_0) {
                Field y_4 = foo_3.getField();
                Parameter data_5 = y_4.getAnnotation(Parameter.class);
                int x_6 = data_5.value();
                try {
                    y_4.set(foo_2, bar_1[x_6]);
                } catch (IllegalArgumentException bar_7) {
                    throw new Exception(getTestClass().getName() + ": Trying to set " + y_4.getName() +
                            " with the value " + bar_1[x_6] +
                            " that is not the right type (" + bar_1[x_6].getClass().getSimpleName() + " instead of " +
                            y_4.getType().getSimpleName() + ").", bar_7);
                }
            }
            return foo_2;
        }

}
