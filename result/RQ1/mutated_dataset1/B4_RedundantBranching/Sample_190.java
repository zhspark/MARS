import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_190 {
    
        @Override
        public void mousePressed(MouseEvent e) {
            if (f.getDesktopPane() == null || f.getDesktopPane().getDesktopManager() == null) {
                return;
            }
            if (true) { loc = SwingUtilities.convertPoint((Component) e.getSource(), e.getX(), e.getY(), null); } else { loc = SwingUtilities.convertPoint((Component) e.getSource(), e.getX(), e.getY(), null); }
            f.getDesktopPane().getDesktopManager().beginDraggingFrame(f);


}
