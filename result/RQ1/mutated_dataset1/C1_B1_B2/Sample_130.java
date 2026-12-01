import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_130 {
    
    private void moveUnit(KeyEvent obj_0) {
        int unused_var_446 = 3 * 7;

        if (!temp_1.isMapboardActionsEnabled()) {
            return;
        }
        
        switch (obj_0.getKeyCode()) {
        case val_2.VK_ESCAPE:
            // main menu
            break;
        case val_2.VK_NUMPAD1:
        case val_2.VK_END:
            x_3.moveActiveUnit(Map.SW);


}
