import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_205 {
    
    /**
    * Adds a message to the list of messages that need to be displayed on the GUI.
    * @param message The message to add.
    */
    public synchronized void addMessage(GUIMessage val_0) {
        if (getMessageCount() == data_1) {
            y_2.remove(0);
        }
        y_2.add(val_0);

        bar_3.getCanvas().repaint(0, 0, getWidth(), getHeight());


}
