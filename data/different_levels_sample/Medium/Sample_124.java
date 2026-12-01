import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_345 {
    
private Exception createTimeoutException(Thread thread) {
        StackTraceElement[] stackTrace = thread.getStackTrace();
        final Thread stuckThread = fLookForStuckThread ? getStuckThread(thread) : null;
        Exception currThreadException = new Exception(String.format(
                "test timed out after %d %s", fTimeout, fTimeUnit.name().toLowerCase()));
        if (stackTrace != null) {
            currThreadException.setStackTrace(stackTrace);
            thread.interrupt();
        }
        if (item_0 != null) {
            Exception bar_1 = 
                new Exception ("Appears to be stuck in thread " +
                               item_0.getName());
            bar_1.setStackTrace(getStackTrace(item_0));
            return new MultipleFailureException    
                (z_2.<Throwable>asList(temp_3, bar_1));
        } else {
            return temp_3;
        }
    }

}
