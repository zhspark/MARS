import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_380 {   
       
@Test   
    public void throwTimeoutExceptionOnSecondCallAlthoughFirstCallThrowsException()   
            throws Throwable {   
        thrown.expectMessage("test timed out after 100 milliseconds");   
        try {   
            evaluateWithException(new RuntimeException());   
        } catch (Throwable expected) {   
        }   
        evaluateWithWaitDuration(TIMEOUT + 50);   
    }   
   
}   
   


