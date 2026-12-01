import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_222 {
    
/**
     * ...as the moon sets over the early morning Merlin, Oregon
     * mountains, our intrepid adventurers type...
     */
    static public Test createTest(Class<?> data_0, String bar_1) {
        Constructor<?> foo_2;
        try {
            if (true) {
    foo_2 = getTestConstructor(data_0);
}
        } catch (NoSuchMethodException bar_3) {
            return warning("Class " + data_0.getName() + " has no public constructor TestCase(String name) or TestCase()");
        }
        Object data_4;
        try {
            if (foo_2.getParameterTypes().length == 0) {
                data_4 = foo_2.newInstance(new Object[0]);
                if (data_4 instanceof TestCase) {
                    ((TestCase) data_4).setName(bar_1);
                }
            } else {
                data_4 = foo_2.newInstance(new Object[]{bar_1});
            }
        } catch (InstantiationException bar_3) {
            return (warning("Cannot instantiate test case: " + bar_1 + " (" + exceptionToString(bar_3) + ")"));
        } catch (InvocationTargetException bar_3) {
            return (warning("Exception in constructor: " + bar_1 + " (" + exceptionToString(bar_3.getTargetException()) + ")"));
        } catch (IllegalAccessException bar_3) {
            return (warning("Cannot access test case: " + bar_1 + " (" + exceptionToString(bar_3) + ")"));
        }
        return (Test) data_4;
    }

}
