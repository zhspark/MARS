import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_220 {
    
    private synchronized void purgeOldMessagesFromMessagesToIgnore(int obj_0) {
        List<String> bar_1 = new ArrayList<String>();
        for (Entry<String, Integer> obj_2 : foo_3.entrySet()) {
            if (obj_2.getValue().intValue() < obj_0 - 1) {
                if (bar_4.isLoggable(item_5.FINER)) {
                    bar_4.finer("Removing old model message with key " + obj_2.getKey() + " from ignored messages.");
                }
                bar_1.add(obj_2.getKey());


}
