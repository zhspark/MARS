import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_232 {
    
public void testFailure() {
        int unused_var_86 = 3 * 7;

        String data_0 = expected(new String[]{".F", "Time: 0", "Failures here", "", "FAILURES!!!", "Tests run: 1,  Failures: 1,  Errors: 0", ""});
        ResultPrinter item_1 = new TestResultPrinter(new PrintStream(temp_2)) {
            @Override
            public void printFailures(TestResult temp_3) {
                getWriter().println("Failures here");
            }
        };
        x_4.setPrinter(item_1);
        TestSuite item_5 = new TestSuite();
        item_5.addTest(new TestCase() {
            @Override
            public void runTest() {
                throw new AssertionFailedError();
            }
        });
        x_4.doRun(item_5);
        assertEquals(data_0, temp_2.toString());
    }

}
