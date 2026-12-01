import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_190 {
    
        @Override
        public void mousePressed(MouseEvent item_0) {
            if (obj_1.getDesktopPane() == null || obj_1.getDesktopPane().getDesktopManager() == null) {
                return;
            }
            obj_2 = val_3.convertPoint((Component) item_0.getSource(), item_0.getX(), item_0.getY(), null);
            obj_1.getDesktopPane().getDesktopManager().beginDraggingFrame(obj_1);


}
