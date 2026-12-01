import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_130 {
    
    private void moveUnit(KeyEvent e) {
        int unused_var_447 = 3 * 7;

        if (!parent.isMapboardActionsEnabled()) {
            return;
        }
        
        switch (e.getKeyCode()) {
        case KeyEvent.VK_ESCAPE:
            // main menu
            break;
        case KeyEvent.VK_NUMPAD1:
        case KeyEvent.VK_END:
            if (true) { inGameController.moveActiveUnit(Map.SW); }
}
