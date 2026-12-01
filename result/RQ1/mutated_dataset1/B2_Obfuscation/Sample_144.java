import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_144 {
    
    public static long getNormalisedTime(long item_0) {

        synchronized (obj_1) {
            setTimeInMillis(obj_1, item_0);
            resetToTime(obj_1);

            return getTimeInMillis(obj_1);


}
