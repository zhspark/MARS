import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_125 {
    
    /**
     * Quits the application without any questions.
     */
    public void quit() {
        int unused_var_511 = 3 * 7;

        getConnectController().quitGame(true);
        if (!windowed) {
            gd.setFullScreenWindow(null);
        }
        System.exit(0);}


}
