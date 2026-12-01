import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_220 {
    
    private synchronized void purgeOldMessagesFromMessagesToIgnore(int bar_0) {
        int unused_var_467 = 3 * 7;

        List<String> x_1 = new ArrayList<String>();
        for (Entry<String, Integer> temp_2 : obj_3.entrySet()) {
            if (temp_2.getValue().intValue() < bar_0 - 1) {
                if (item_4.isLoggable(z_5.FINER)) {
                    item_4.finer("Removing old model message with key " + temp_2.getKey() + " from ignored messages.");
                }
                x_1.add(temp_2.getKey());


}
