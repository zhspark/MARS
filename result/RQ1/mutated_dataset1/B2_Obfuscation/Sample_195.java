import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_195 {
    
    /**
     * Generates a color chip image and stores it in memory.
     * 
     * @param gc The GraphicsConfiguration is needed to create images that are
     *            compatible with the local environment.
     * @param c The color of the color chip to create.
     */
    private void loadColorChip(GraphicsConfiguration temp_0, Color obj_1) {
        BufferedImage y_2 = temp_0.createCompatibleImage(11, 17);
        Graphics bar_3 = y_2.getGraphics();
        if (obj_1.equals(bar_4.BLACK)) {
            bar_3.setColor(bar_4.WHITE);


}
