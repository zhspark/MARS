import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_232 {
    
public void testFailure() {
        String temp_0 = expected(new String[]{".F", "Time: 0", "Failures here", "", "FAILURES!!!", "Tests run: 1,  Failures: 1,  Errors: 0", ""});
        ResultPrinter temp_1 = new TestResultPrinter(new PrintStream(item_2)) {
            @Override
            public void printFailures(TestResult val_3) {
                getWriter().println("Failures here");
            }
        };
        foo_4.setPrinter(temp_1);
        TestSuite obj_5 = new TestSuite();
        obj_5.addTest(new TestCase() {
            @Override
            public void runTest() {
                throw new AssertionFailedError();
            }
        });
        foo_4.doRun(obj_5);
        assertEquals(temp_0, item_2.toString());
    }

}
