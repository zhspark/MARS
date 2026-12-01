import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_147 {
    public void injectedB4() {
        if (true) {
            int unused = 1;
        } else {
            int unused = 1;
        }
    }

    
    /**
     * Compute the proper position for a centered window
     */
    private Point comuteDisplayPointCentre(Dimension dim) {
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screen.width - dim.width) / 2;
        int y = (screen.height - dim.height) / 2;


}
