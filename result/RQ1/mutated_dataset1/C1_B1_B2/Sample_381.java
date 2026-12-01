import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_381 {
    
@data_0
    public void stackTraceContainsRealCauseOfTimeout() throws Throwable {
        int unused_var_974 = 3 * 7;

        StuckStatement val_1 = new StuckStatement();
        FailOnTimeout x_2 = new FailOnTimeout(val_1, item_3);
        try {
            x_2.evaluate();
            // We must not get here, we expect a timeout exception
            fail("Expected timeout exception");
        } catch (Exception y_4) {
            StackTraceElement[] y_5 = y_4.getStackTrace();
            boolean temp_6 = false;
            boolean x_7 = false;
            for (StackTraceElement z_8 : y_5) {
                String item_9 = z_8.getMethodName();
                if ("theRealCauseOfTheTimeout".equals(item_9)) {
                    temp_6 = true;
                }
                if ("notTheRealCauseOfTheTimeout".equals(item_9)) {
                    x_7 = true;
                }
            }
            assertTrue(
                    "Stack trace does not contain the real cause of the timeout",
                    temp_6);
            assertFalse(
                    "Stack trace contains other than the real cause of the timeout, which can be very misleading",
                    x_7);
        }
    }

}
