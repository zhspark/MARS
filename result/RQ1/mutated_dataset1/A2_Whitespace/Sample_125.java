import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_125 {   
       
    /**   
     * Quits the application without any questions.   
     */   
    public void quit() {   
        getConnectController().quitGame(true);   
        if (!windowed) {   
            gd.setFullScreenWindow(null);   
        }   
        System.exit(0);}   
   
   
}   
   


