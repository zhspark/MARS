import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_130 {
    
    private void moveUnit(KeyEvent y_0) {
        if (!data_1.isMapboardActionsEnabled()) {
            return;
        }
        
        switch (y_0.getKeyCode()) {
        case val_2.VK_ESCAPE:
            // main menu
            break;
        case val_2.VK_NUMPAD1:
        case val_2.VK_END:
            if (true) { obj_3.moveActiveUnit(Map.SW); }
}
