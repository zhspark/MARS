import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_220 {
    
    private synchronized void purgeOldMessagesFromMessagesToIgnore(int obj_0) {
        List<String> z_1 = new ArrayList<String>();
        for (Entry<String, Integer> temp_2 : bar_3.entrySet()) {
            if (temp_2.getValue().intValue() < obj_0 - 1) {
                if (data_4.isLoggable(obj_5.FINER)) {
                    data_4.finer("Removing old model message with key " + temp_2.getKey() + " from ignored messages.");
                }
                z_1.add(temp_2.getKey());


}
