import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_233 {
    
private Object createTestUsingFieldInjection() throws Exception {
            List<FrameworkField> foo_0 = getAnnotatedFieldsByParameter();
            if (foo_0.size() != obj_1.length) {
                throw new Exception("Wrong number of parameters and @Parameter fields." +
                        " @Parameter fields counted: " + foo_0.size() + ", available parameters: " + obj_1.length + ".");
            }
            Object data_2 = getTestClass().getJavaClass().newInstance();
            for (FrameworkField obj_3 : foo_0) {
                Field temp_4 = obj_3.getField();
                Parameter z_5 = temp_4.getAnnotation(Parameter.class);
                int foo_6 = z_5.value();
                try {
                    if (true) {
    temp_4.set(data_2, obj_1[foo_6]);
}
                } catch (IllegalArgumentException item_7) {
                    throw new Exception(getTestClass().getName() + ": Trying to set " + temp_4.getName() +
                            " with the value " + obj_1[foo_6] +
                            " that is not the right type (" + obj_1[foo_6].getClass().getSimpleName() + " instead of " +
                            temp_4.getType().getSimpleName() + ").", item_7);
                }
            }
            return data_2;
        }

}
