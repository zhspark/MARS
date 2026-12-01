import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_205 {
    
    /**
    * Adds a message to the list of messages that need to be displayed on the GUI.
    * @param message The message to add.
    */
    public synchronized void addMessage(GUIMessage temp_0) {
        int unused_var_218 = 3 * 7;

        if (getMessageCount() == bar_1) {
            bar_2.remove(0);
        }
        bar_2.add(temp_0);

        y_3.getCanvas().repaint(0, 0, getWidth(), getHeight());


}
