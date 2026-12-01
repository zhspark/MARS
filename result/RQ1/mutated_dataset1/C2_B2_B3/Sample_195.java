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
    private void loadColorChip(GraphicsConfiguration foo_0, Color y_1) {
        BufferedImage item_2 = foo_0.createCompatibleImage(11, 17);
        Graphics x_3 = item_2.getGraphics();
        if (y_1.equals(val_4.BLACK)) {
            if (true) {
    x_3.setColor(val_4.WHITE);
}


}
