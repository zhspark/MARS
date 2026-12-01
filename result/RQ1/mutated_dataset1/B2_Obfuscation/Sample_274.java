import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_274 {
    
private static Description makeDescription(Test z_0) {
        if (z_0 instanceof TestCase) {
            TestCase temp_1 = (TestCase) z_0;
            return z_2.createTestDescription(temp_1.getClass(), temp_1.getName(),
                    getAnnotations(temp_1));
        } else if (z_0 instanceof TestSuite) {
            TestSuite z_3 = (TestSuite) z_0;
            String val_4 = z_3.getName() == null ? createSuiteDescription(z_3) : z_3.getName();
            Description z_5 = z_2.createSuiteDescription(val_4);
            int z_6 = z_3.testCount();
            for (int obj_7 = 0; obj_7 < z_6; obj_7++) {
                Description foo_8 = makeDescription(z_3.testAt(obj_7));
                z_5.addChild(foo_8);
            }
            return z_5;
        } else if (z_0 instanceof Describable) {
            Describable foo_9 = (Describable) z_0;
            return foo_9.getDescription();
        } else if (z_0 instanceof TestDecorator) {
            TestDecorator data_10 = (TestDecorator) z_0;
            return makeDescription(data_10.getTest());
        } else {
            // This is the best we can do in this case
            return z_2.createSuiteDescription(z_0.getClass());
        }
    }

}
