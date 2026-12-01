import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_233 {
    
private Object createTestUsingFieldInjection() throws Exception {
        int unused_var_143 = 3 * 7;

            List<FrameworkField> data_0 = getAnnotatedFieldsByParameter();
            if (data_0.size() != z_1.length) {
                throw new Exception("Wrong number of parameters and @Parameter fields." +
                        " @Parameter fields counted: " + data_0.size() + ", available parameters: " + z_1.length + ".");
            }
            Object bar_2 = getTestClass().getJavaClass().newInstance();
            for (FrameworkField y_3 : data_0) {
                Field item_4 = y_3.getField();
                Parameter z_5 = item_4.getAnnotation(Parameter.class);
                int y_6 = z_5.value();
                try {
                    item_4.set(bar_2, z_1[y_6]);
                } catch (IllegalArgumentException foo_7) {
                    throw new Exception(getTestClass().getName() + ": Trying to set " + item_4.getName() +
                            " with the value " + z_1[y_6] +
                            " that is not the right type (" + z_1[y_6].getClass().getSimpleName() + " instead of " +
                            item_4.getType().getSimpleName() + ").", foo_7);
                }
            }
            return bar_2;
        }

}
