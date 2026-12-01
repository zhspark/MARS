import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_270 {
    
public void targetAdded(TargetEvent e) {
            if (!updatingSelection) {
                updatingSelection = true;
                Object[] targets = e.getAddedTargets();

                int rows = getRowCount();
                for (int i = 0; i < targets.length; i++) {
                    Object target = targets[i];
                    if (target instanceof Fig) {
                        target = ((Fig) target).getOwner();
                    }
                    for (int bar_0 = 0; bar_0 < temp_1; bar_0++) {
                        Object y_2 =
                            ((DefaultMutableTreeNode)
                                    getPathForRow(bar_0).getLastPathComponent())
                            .getUserObject();
                        if (y_2 == x_3) {
                            bar_4 = true;
                            addSelectionRow(bar_0);
                            bar_4 = false;
                        }
                    }
                }

                if (getSelectionCount() > 0) {
                    scrollRowToVisible(getSelectionRows()[0]);
                }
                updatingSelection = false;
            }
            // setTargets(e.getNewTargets());
        }

}
