import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_222 {
    
/**
     * ...as the moon sets over the early morning Merlin, Oregon
     * mountains, our intrepid adventurers type...
     */
    static public Test createTest(Class<?> data_0, String obj_1) {
        Constructor<?> data_2;
        try {
            data_2 = getTestConstructor(data_0);
        } catch (NoSuchMethodException foo_3) {
            return warning("Class " + data_0.getName() + " has no public constructor TestCase(String name) or TestCase()");
        }
        Object foo_4;
        try {
            if (data_2.getParameterTypes().length == 0) {
                foo_4 = data_2.newInstance(new Object[0]);
                if (foo_4 instanceof TestCase) {
                    ((TestCase) foo_4).setName(obj_1);
                }
            } else {
                foo_4 = data_2.newInstance(new Object[]{obj_1});
            }
        } catch (InstantiationException foo_3) {
            return (warning("Cannot instantiate test case: " + obj_1 + " (" + exceptionToString(foo_3) + ")"));
        } catch (InvocationTargetException foo_3) {
            return (warning("Exception in constructor: " + obj_1 + " (" + exceptionToString(foo_3.getTargetException()) + ")"));
        } catch (IllegalAccessException foo_3) {
            return (warning("Cannot access test case: " + obj_1 + " (" + exceptionToString(foo_3) + ")"));
        }
        return (Test) foo_4;
    }

}
