import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_130 {
    
    private void moveUnit(KeyEvent val_0) {
        if (!data_1.isMapboardActionsEnabled()) {
            return;
        }
        
        switch (val_0.getKeyCode()) {
        case x_2.VK_ESCAPE:
            // main menu
            break;
        case x_2.VK_NUMPAD1:
        case x_2.VK_END:
            val_3.moveActiveUnit(Map.SW);


}
