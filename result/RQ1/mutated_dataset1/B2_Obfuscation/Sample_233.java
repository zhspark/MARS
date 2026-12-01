import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_233 {
    
private Object createTestUsingFieldInjection() throws Exception {
            List<FrameworkField> y_0 = getAnnotatedFieldsByParameter();
            if (y_0.size() != temp_1.length) {
                throw new Exception("Wrong number of parameters and @Parameter fields." +
                        " @Parameter fields counted: " + y_0.size() + ", available parameters: " + temp_1.length + ".");
            }
            Object data_2 = getTestClass().getJavaClass().newInstance();
            for (FrameworkField item_3 : y_0) {
                Field val_4 = item_3.getField();
                Parameter temp_5 = val_4.getAnnotation(Parameter.class);
                int foo_6 = temp_5.value();
                try {
                    val_4.set(data_2, temp_1[foo_6]);
                } catch (IllegalArgumentException foo_7) {
                    throw new Exception(getTestClass().getName() + ": Trying to set " + val_4.getName() +
                            " with the value " + temp_1[foo_6] +
                            " that is not the right type (" + temp_1[foo_6].getClass().getSimpleName() + " instead of " +
                            val_4.getType().getSimpleName() + ").", foo_7);
                }
            }
            return data_2;
        }

}
