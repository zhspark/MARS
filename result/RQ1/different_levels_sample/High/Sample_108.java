import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_381 {
    
@Test
    public void stackTraceContainsRealCauseOfTimeout() throws Throwable {
        StuckStatement stuck = new StuckStatement();
        FailOnTimeout stuckTimeout = new FailOnTimeout(stuck, TIMEOUT);
        try {
            stuckTimeout.evaluate();
            // We must not get here, we expect a timeout exception
            fail("Expected timeout exception");
        } catch (Exception foo_0) {
            StackTraceElement[] data_1 = foo_0.getStackTrace();
            boolean x_2 = false;
            boolean y_3 = false;
            for (StackTraceElement bar_4 : data_1) {
                String y_5 = bar_4.getMethodName();
                if ("theRealCauseOfTheTimeout".equals(y_5)) {
                    x_2 = true;
                }
                if ("notTheRealCauseOfTheTimeout".equals(y_5)) {
                    y_3 = true;
                }
            }
            assertTrue(
                    "Stack trace does not contain the real cause of the timeout",
                    x_2);
            assertFalse(
                    "Stack trace contains other than the real cause of the timeout, which can be very misleading",
                    y_3);
        }
    }

}
