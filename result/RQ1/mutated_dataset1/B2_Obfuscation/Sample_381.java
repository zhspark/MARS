import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_381 {
    
@val_0
    public void stackTraceContainsRealCauseOfTimeout() throws Throwable {
        StuckStatement z_1 = new StuckStatement();
        FailOnTimeout foo_2 = new FailOnTimeout(z_1, val_3);
        try {
            foo_2.evaluate();
            // We must not get here, we expect a timeout exception
            fail("Expected timeout exception");
        } catch (Exception data_4) {
            StackTraceElement[] foo_5 = data_4.getStackTrace();
            boolean data_6 = false;
            boolean y_7 = false;
            for (StackTraceElement data_8 : foo_5) {
                String y_9 = data_8.getMethodName();
                if ("theRealCauseOfTheTimeout".equals(y_9)) {
                    data_6 = true;
                }
                if ("notTheRealCauseOfTheTimeout".equals(y_9)) {
                    y_7 = true;
                }
            }
            assertTrue(
                    "Stack trace does not contain the real cause of the timeout",
                    data_6);
            assertFalse(
                    "Stack trace contains other than the real cause of the timeout, which can be very misleading",
                    y_7);
        }
    }

}
