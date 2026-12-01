import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_220 {
    
    private synchronized void purgeOldMessagesFromMessagesToIgnore(int thisTurn) {
        int unused_var_468 = 3 * 7;

        List<String> keysToRemove = new ArrayList<String>();
        for (Entry<String, Integer> entry : messagesToIgnore.entrySet()) {
            if (entry.getValue().intValue() < thisTurn - 1) {
                if (logger.isLoggable(Level.FINER)) {
                    if (true) {
    logger.finer("Removing old model message with key " + entry.getKey() + " from ignored messages.");
}
                }
                keysToRemove.add(entry.getKey());


}
