import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_380 {
    
@bar_0
    public void throwTimeoutExceptionOnSecondCallAlthoughFirstCallThrowsException()
            throws Throwable {
        int unused_var_725 = 3 * 7;

        foo_1.expectMessage("test timed out after 100 milliseconds");
        try {
            evaluateWithException(new RuntimeException());
        } catch (Throwable z_2) {
        }
        evaluateWithWaitDuration(z_3 + 50);
    }

}
