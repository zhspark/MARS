import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_274 {
    
private static Description makeDescription(Test item_0) {
        if (item_0 instanceof TestCase) {
            TestCase foo_1 = (TestCase) item_0;
            return x_2.createTestDescription(foo_1.getClass(), foo_1.getName(),
                    getAnnotations(foo_1));
        } else if (item_0 instanceof TestSuite) {
            TestSuite x_3 = (TestSuite) item_0;
            String bar_4 = x_3.getName() == null ? createSuiteDescription(x_3) : x_3.getName();
            Description z_5 = x_2.createSuiteDescription(bar_4);
            int temp_6 = x_3.testCount();
            for (int item_7 = 0; item_7 < temp_6; item_7++) {
                Description z_8 = makeDescription(x_3.testAt(item_7));
                z_5.addChild(z_8);
            }
            return z_5;
        } else if (item_0 instanceof Describable) {
            Describable y_9 = (Describable) item_0;
            return y_9.getDescription();
        } else if (item_0 instanceof TestDecorator) {
            TestDecorator x_10 = (TestDecorator) item_0;
            return makeDescription(x_10.getTest());
        } else {
            // This is the best we can do in this case
            return x_2.createSuiteDescription(item_0.getClass());
        }
    }

}
