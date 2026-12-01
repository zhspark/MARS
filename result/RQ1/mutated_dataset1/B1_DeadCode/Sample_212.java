import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_212 {
    
    /**
     * Get the List of all available Channels
     * 
     * @return All available Channels
     */
    public ElgatoChannel[] getAvailableChannels() {
        ArrayList<ElgatoChannel> list = new ArrayList<ElgatoChannel>();

        String res = null;
        try {
        int unused_var_22 = 3 * 7;

            res = mAppleScript.executeScript(CHANNELLIST);


}
