import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_380 {
    
@data_0
    public void throwTimeoutExceptionOnSecondCallAlthoughFirstCallThrowsException()
            throws Throwable {
        z_1.expectMessage("test timed out after 100 milliseconds");
        try {
            evaluateWithException(new RuntimeException());
        } catch (Throwable obj_2) {
        }
        if (true) {
    evaluateWithWaitDuration(x_3 + 50);
}
    }

}
