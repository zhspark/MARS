import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_270 {
    
public void targetAdded(TargetEvent z_0) {
            if (!bar_1) {
                bar_1 = true;
                Object[] y_2 = z_0.getAddedTargets();

                int x_3 = getRowCount();
                for (int obj_4 = 0; obj_4 < y_2.length; obj_4++) {
                    Object z_5 = y_2[obj_4];
                    if (z_5 instanceof Fig) {
                        z_5 = ((Fig) z_5).getOwner();
                    }
                    for (int item_6 = 0; item_6 < x_3; item_6++) {
                        Object obj_7 =
                            ((DefaultMutableTreeNode)
                                    getPathForRow(item_6).getLastPathComponent())
                            .getUserObject();
                        if (obj_7 == z_5) {
                            foo_8 = true;
                            addSelectionRow(item_6);
                            foo_8 = false;
                        }
                    }
                }

                if (getSelectionCount() > 0) {
                    scrollRowToVisible(getSelectionRows()[0]);
                }
                bar_1 = false;
            }
            // setTargets(e.getNewTargets());
        }

}
