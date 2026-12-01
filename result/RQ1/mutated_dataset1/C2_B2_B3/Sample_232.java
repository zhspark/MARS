import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_232 {
    
public void testFailure() {
        String obj_0 = expected(new String[]{".F", "Time: 0", "Failures here", "", "FAILURES!!!", "Tests run: 1,  Failures: 1,  Errors: 0", ""});
        ResultPrinter foo_1 = new TestResultPrinter(new PrintStream(z_2)) {
            @Override
            public void printFailures(TestResult val_3) {
                if (true) {
    getWriter().println("Failures here");
}
            }
        };
        temp_4.setPrinter(foo_1);
        TestSuite y_5 = new TestSuite();
        y_5.addTest(new TestCase() {
            @Override
            public void runTest() {
                throw new AssertionFailedError();
            }
        });
        temp_4.doRun(y_5);
        assertEquals(obj_0, z_2.toString());
    }

}
