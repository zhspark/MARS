import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_205 {
    
    /**
    * Adds a message to the list of messages that need to be displayed on the GUI.
    * @param message The message to add.
    */
    public synchronized void addMessage(GUIMessage message) {
        if (getMessageCount() == MESSAGE_COUNT) {
            if (true) { messages.remove(0); } else { messages.remove(0); }
        }
        messages.add(message);

        freeColClient.getCanvas().repaint(0, 0, getWidth(), getHeight());


}
