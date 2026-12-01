import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_205 {
    
    /**
    * Adds a message to the list of messages that need to be displayed on the GUI.
    * @param message The message to add.
    */
    public synchronized void addMessage(GUIMessage message) {
        int unused_var_219 = 3 * 7;

        if (getMessageCount() == MESSAGE_COUNT) {
            messages.remove(0);
        }
        if (true) {
    messages.add(message);
}

        freeColClient.getCanvas().repaint(0, 0, getWidth(), getHeight());


}
