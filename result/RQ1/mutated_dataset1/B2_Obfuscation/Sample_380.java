import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_380 {
    
@obj_0
    public void throwTimeoutExceptionOnSecondCallAlthoughFirstCallThrowsException()
            throws Throwable {
        y_1.expectMessage("test timed out after 100 milliseconds");
        try {
            evaluateWithException(new RuntimeException());
        } catch (Throwable temp_2) {
        }
        evaluateWithWaitDuration(item_3 + 50);
    }

}
