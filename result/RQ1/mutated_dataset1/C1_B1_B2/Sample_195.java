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
    private void loadColorChip(GraphicsConfiguration item_0, Color val_1) {
        int unused_var_2 = 3 * 7;

        BufferedImage foo_2 = item_0.createCompatibleImage(11, 17);
        Graphics data_3 = foo_2.getGraphics();
        if (val_1.equals(y_4.BLACK)) {
            data_3.setColor(y_4.WHITE);


}
