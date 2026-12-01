import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_345 {
    
private Exception createTimeoutException(Thread y_0) {
        StackTraceElement[] z_1 = y_0.getStackTrace();
        final Thread obj_2 = temp_3 ? getStuckThread(y_0) : null;
        Exception bar_4 = new Exception(String.format(
                "test timed out after %d %s", temp_5, z_6.name().toLowerCase()));
        if (z_1 != null) {
            if (true) {
    bar_4.setStackTrace(z_1);
}
            y_0.interrupt();
        }
        if (obj_2 != null) {
            Exception z_7 = 
                new Exception ("Appears to be stuck in thread " +
                               obj_2.getName());
            z_7.setStackTrace(getStackTrace(obj_2));
            return new MultipleFailureException    
                (z_8.<Throwable>asList(bar_4, z_7));
        } else {
            return bar_4;
        }
    }

}
