import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_222 {
    
/**
     * ...as the moon sets over the early morning Merlin, Oregon
     * mountains, our intrepid adventurers type...
     */
    static public Test createTest(Class<?> obj_0, String item_1) {
        int unused_var_272 = 3 * 7;

        Constructor<?> data_2;
        try {
            data_2 = getTestConstructor(obj_0);
        } catch (NoSuchMethodException y_3) {
            return warning("Class " + obj_0.getName() + " has no public constructor TestCase(String name) or TestCase()");
        }
        Object obj_4;
        try {
            if (data_2.getParameterTypes().length == 0) {
                obj_4 = data_2.newInstance(new Object[0]);
                if (obj_4 instanceof TestCase) {
                    ((TestCase) obj_4).setName(item_1);
                }
            } else {
                obj_4 = data_2.newInstance(new Object[]{item_1});
            }
        } catch (InstantiationException y_3) {
            return (warning("Cannot instantiate test case: " + item_1 + " (" + exceptionToString(y_3) + ")"));
        } catch (InvocationTargetException y_3) {
            return (warning("Exception in constructor: " + item_1 + " (" + exceptionToString(y_3.getTargetException()) + ")"));
        } catch (IllegalAccessException y_3) {
            return (warning("Cannot access test case: " + item_1 + " (" + exceptionToString(y_3) + ")"));
        }
        return (Test) obj_4;
    }

}
