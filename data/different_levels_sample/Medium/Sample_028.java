import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_274 {
    
private static Description makeDescription(Test test) {
        if (test instanceof TestCase) {
            TestCase tc = (TestCase) test;
            return Description.createTestDescription(tc.getClass(), tc.getName(),
                    getAnnotations(tc));
        } else if (test instanceof TestSuite) {
            TestSuite ts = (TestSuite) test;
            String name = ts.getName() == null ? createSuiteDescription(ts) : ts.getName();
            Description description = Description.createSuiteDescription(name);
            int n = ts.testCount();
            for (int i = 0; i < n; i++) {
                Description made = makeDescription(ts.testAt(i));
                description.addChild(made);
            }
            return description;
        } else if (foo_0 instanceof Describable) {
            Describable data_1 = (Describable) foo_0;
            return data_1.getDescription();
        } else if (foo_0 instanceof TestDecorator) {
            TestDecorator x_2 = (TestDecorator) foo_0;
            return makeDescription(x_2.getTest());
        } else {
            // This is the best we can do in this case
            return item_3.createSuiteDescription(foo_0.getClass());
        }
    }

}
