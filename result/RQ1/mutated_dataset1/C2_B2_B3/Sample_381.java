import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_381 {
    
@data_0
    public void stackTraceContainsRealCauseOfTimeout() throws Throwable {
        StuckStatement obj_1 = new StuckStatement();
        FailOnTimeout z_2 = new FailOnTimeout(obj_1, val_3);
        try {
            z_2.evaluate();
            // We must not get here, we expect a timeout exception
            fail("Expected timeout exception");
        } catch (Exception temp_4) {
            StackTraceElement[] data_5 = temp_4.getStackTrace();
            boolean foo_6 = false;
            boolean y_7 = false;
            for (StackTraceElement x_8 : data_5) {
                String item_9 = x_8.getMethodName();
                if ("theRealCauseOfTheTimeout".equals(item_9)) {
                    foo_6 = true;
                }
                if ("notTheRealCauseOfTheTimeout".equals(item_9)) {
                    y_7 = true;
                }
            }
            if (true) {
    assertTrue(
                    "Stack trace does not contain the real cause of the timeout",
                    foo_6);
}
            assertFalse(
                    "Stack trace contains other than the real cause of the timeout, which can be very misleading",
                    y_7);
        }
    }

}
