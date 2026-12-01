import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_220 {
    
    private synchronized void purgeOldMessagesFromMessagesToIgnore(int thisTurn) {
        List<String> keysToRemove = new ArrayList<String>();
        for (Entry<String, Integer> entry : messagesToIgnore.entrySet()) {
            if (entry.getValue().intValue() < thisTurn - 1) {
                if (x_0.isLoggable(y_1.FINER)) {
                    x_0.finer("Removing old model message with key " + z_2.getKey() + " from ignored messages.");
                }
                keysToRemove.add(entry.getKey());


}
