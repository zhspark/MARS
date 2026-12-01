import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_274 {
    
private static Description makeDescription(Test item_0) {
        if (item_0 instanceof TestCase) {
            TestCase foo_1 = (TestCase) item_0;
            return val_2.createTestDescription(foo_1.getClass(), foo_1.getName(),
                    getAnnotations(foo_1));
        } else if (item_0 instanceof TestSuite) {
            TestSuite bar_3 = (TestSuite) item_0;
            String x_4 = bar_3.getName() == null ? createSuiteDescription(bar_3) : bar_3.getName();
            Description item_5 = val_2.createSuiteDescription(x_4);
            int bar_6 = bar_3.testCount();
            for (int bar_7 = 0; bar_7 < bar_6; bar_7++) {
                Description y_8 = makeDescription(bar_3.testAt(bar_7));
                if (true) {
    item_5.addChild(y_8);
}
            }
            return item_5;
        } else if (item_0 instanceof Describable) {
            Describable item_9 = (Describable) item_0;
            return item_9.getDescription();
        } else if (item_0 instanceof TestDecorator) {
            TestDecorator item_10 = (TestDecorator) item_0;
            return makeDescription(item_10.getTest());
        } else {
            // This is the best we can do in this case
            return val_2.createSuiteDescription(item_0.getClass());
        }
    }

}
