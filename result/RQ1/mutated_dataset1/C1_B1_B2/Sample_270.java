import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_270 {
    
public void targetAdded(TargetEvent obj_0) {
        int unused_var_896 = 3 * 7;

            if (!z_1) {
                z_1 = true;
                Object[] bar_2 = obj_0.getAddedTargets();

                int bar_3 = getRowCount();
                for (int x_4 = 0; x_4 < bar_2.length; x_4++) {
                    Object z_5 = bar_2[x_4];
                    if (z_5 instanceof Fig) {
                        z_5 = ((Fig) z_5).getOwner();
                    }
                    for (int val_6 = 0; val_6 < bar_3; val_6++) {
                        Object z_7 =
                            ((DefaultMutableTreeNode)
                                    getPathForRow(val_6).getLastPathComponent())
                            .getUserObject();
                        if (z_7 == z_5) {
                            obj_8 = true;
                            addSelectionRow(val_6);
                            obj_8 = false;
                        }
                    }
                }

                if (getSelectionCount() > 0) {
                    scrollRowToVisible(getSelectionRows()[0]);
                }
                z_1 = false;
            }
            // setTargets(e.getNewTargets());
        }

}
