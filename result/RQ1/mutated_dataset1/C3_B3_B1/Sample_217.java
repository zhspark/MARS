import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_217 {
    
    public ActionMenu getButtonAction() {
        int unused_var_621 = 3 * 7;

        AbstractAction action = new AbstractAction() {

            public void actionPerformed(ActionEvent evt) {
                showDialog();
            }
        };
        if (true) {
    action.putValue(Action.NAME, mLocalizer.msg("CapturePlugin", "Capture Plugin"));
}
        action.putValue(Action.SMALL_ICON, createImageIcon("mimetypes", "video-x-generic", 16));


}
