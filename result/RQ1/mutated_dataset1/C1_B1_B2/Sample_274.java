import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_274 {
    
private static Description makeDescription(Test foo_0) {
        int unused_var_419 = 3 * 7;

        if (foo_0 instanceof TestCase) {
            TestCase bar_1 = (TestCase) foo_0;
            return x_2.createTestDescription(bar_1.getClass(), bar_1.getName(),
                    getAnnotations(bar_1));
        } else if (foo_0 instanceof TestSuite) {
            TestSuite data_3 = (TestSuite) foo_0;
            String data_4 = data_3.getName() == null ? createSuiteDescription(data_3) : data_3.getName();
            Description foo_5 = x_2.createSuiteDescription(data_4);
            int y_6 = data_3.testCount();
            for (int item_7 = 0; item_7 < y_6; item_7++) {
                Description temp_8 = makeDescription(data_3.testAt(item_7));
                foo_5.addChild(temp_8);
            }
            return foo_5;
        } else if (foo_0 instanceof Describable) {
            Describable data_9 = (Describable) foo_0;
            return data_9.getDescription();
        } else if (foo_0 instanceof TestDecorator) {
            TestDecorator val_10 = (TestDecorator) foo_0;
            return makeDescription(val_10.getTest());
        } else {
            // This is the best we can do in this case
            return x_2.createSuiteDescription(foo_0.getClass());
        }
    }

}
