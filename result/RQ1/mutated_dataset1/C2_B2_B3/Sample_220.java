import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_220 {
    
    private synchronized void purgeOldMessagesFromMessagesToIgnore(int bar_0) {
        List<String> item_1 = new ArrayList<String>();
        for (Entry<String, Integer> z_2 : foo_3.entrySet()) {
            if (z_2.getValue().intValue() < bar_0 - 1) {
                if (temp_4.isLoggable(val_5.FINER)) {
                    if (true) {
    temp_4.finer("Removing old model message with key " + z_2.getKey() + " from ignored messages.");
}
                }
                item_1.add(z_2.getKey());


}
