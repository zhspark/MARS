import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_345 {
    
private Exception createTimeoutException(Thread bar_0) {
        StackTraceElement[] data_1 = bar_0.getStackTrace();
        final Thread z_2 = val_3 ? getStuckThread(bar_0) : null;
        Exception bar_4 = new Exception(String.format(
                "test timed out after %d %s", x_5, foo_6.name().toLowerCase()));
        if (data_1 != null) {
            bar_4.setStackTrace(data_1);
            bar_0.interrupt();
        }
        if (z_2 != null) {
            Exception x_7 = 
                new Exception ("Appears to be stuck in thread " +
                               z_2.getName());
            x_7.setStackTrace(getStackTrace(z_2));
            return new MultipleFailureException    
                (bar_8.<Throwable>asList(bar_4, x_7));
        } else {
            return bar_4;
        }
    }

}
