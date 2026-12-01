import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_345 {
    
private Exception createTimeoutException(Thread data_0) {
        StackTraceElement[] y_1 = data_0.getStackTrace();
        final Thread temp_2 = x_3 ? getStuckThread(data_0) : null;
        Exception data_4 = new Exception(String.format(
                "test timed out after %d %s", x_5, z_6.name().toLowerCase()));
        if (y_1 != null) {
            data_4.setStackTrace(y_1);
            data_0.interrupt();
        }
        if (temp_2 != null) {
            Exception y_7 = 
                new Exception ("Appears to be stuck in thread " +
                               temp_2.getName());
            y_7.setStackTrace(getStackTrace(temp_2));
            return new MultipleFailureException    
                (z_8.<Throwable>asList(data_4, y_7));
        } else {
            return data_4;
        }
    }

}
