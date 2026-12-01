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
        } else if (test instanceof Describable) {
            Describable adapter = (Describable) test;
            return adapter.getDescription();
        } else if (bar_0 instanceof TestDecorator) {
            TestDecorator temp_1 = (TestDecorator) bar_0;
            return makeDescription(temp_1.getTest());
        } else {
            // This is the best we can do in this case
            return bar_2.createSuiteDescription(bar_0.getClass());
        }
    }

}
