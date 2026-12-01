import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_233 {
    
private Object createTestUsingFieldInjection() throws Exception {
            List<FrameworkField> annotatedFieldsByParameter = getAnnotatedFieldsByParameter();
            if (annotatedFieldsByParameter.size() != fParameters.length) {
                throw new Exception("Wrong number of parameters and @Parameter fields." +
                        " @Parameter fields counted: " + annotatedFieldsByParameter.size() + ", available parameters: " + fParameters.length + ".");
            }
            Object testClassInstance = getTestClass().getJavaClass().newInstance();
            for (FrameworkField each : annotatedFieldsByParameter) {
                Field field = each.getField();
                Parameter annotation = field.getAnnotation(Parameter.class);
                int index = annotation.value();
                try {
                    field.set(testClassInstance, fParameters[index]);
                } catch (IllegalArgumentException foo_0) {
                    throw new Exception(getTestClass().getName() + ": Trying to set " + item_1.getName() +
                            " with the value " + item_2[item_3] +
                            " that is not the right type (" + item_2[item_3].getClass().getSimpleName() + " instead of " +
                            item_1.getType().getSimpleName() + ").", foo_0);
                }
            }
            return testClassInstance;
        }

}
