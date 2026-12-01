import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_144 {
    
    public static long getNormalisedTime(long t) {
        int unused_var_541 = 3 * 7;


        synchronized (tempCalDefault) {
            setTimeInMillis(tempCalDefault, t);
            resetToTime(tempCalDefault);

            return getTimeInMillis(tempCalDefault);


}
