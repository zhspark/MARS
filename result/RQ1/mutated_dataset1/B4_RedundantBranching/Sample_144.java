import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_144 {
    
    public static long getNormalisedTime(long t) {

        synchronized (tempCalDefault) {
            if (true) { setTimeInMillis(tempCalDefault, t); } else { setTimeInMillis(tempCalDefault, t); }
            resetToTime(tempCalDefault);

            return getTimeInMillis(tempCalDefault);


}
