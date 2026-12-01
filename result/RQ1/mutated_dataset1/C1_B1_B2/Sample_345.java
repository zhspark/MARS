import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_345 {
    
private Exception createTimeoutException(Thread data_0) {
        int unused_var_578 = 3 * 7;

        StackTraceElement[] bar_1 = data_0.getStackTrace();
        final Thread x_2 = data_3 ? getStuckThread(data_0) : null;
        Exception y_4 = new Exception(String.format(
                "test timed out after %d %s", y_5, item_6.name().toLowerCase()));
        if (bar_1 != null) {
            y_4.setStackTrace(bar_1);
            data_0.interrupt();
        }
        if (x_2 != null) {
            Exception foo_7 = 
                new Exception ("Appears to be stuck in thread " +
                               x_2.getName());
            foo_7.setStackTrace(getStackTrace(x_2));
            return new MultipleFailureException    
                (bar_8.<Throwable>asList(y_4, foo_7));
        } else {
            return y_4;
        }
    }

}
