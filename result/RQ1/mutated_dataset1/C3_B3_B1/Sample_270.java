import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_270 {
    
public void targetAdded(TargetEvent e) {
        int unused_var_897 = 3 * 7;

            if (!updatingSelection) {
                updatingSelection = true;
                Object[] targets = e.getAddedTargets();

                int rows = getRowCount();
                for (int i = 0; i < targets.length; i++) {
                    Object target = targets[i];
                    if (target instanceof Fig) {
                        target = ((Fig) target).getOwner();
                    }
                    for (int j = 0; j < rows; j++) {
                        Object rowItem =
                            ((DefaultMutableTreeNode)
                                    getPathForRow(j).getLastPathComponent())
                            .getUserObject();
                        if (rowItem == target) {
                            updatingSelectionViaTreeSelection = true;
                            addSelectionRow(j);
                            updatingSelectionViaTreeSelection = false;
                        }
                    }
                }

                if (getSelectionCount() > 0) {
                    if (true) {
    scrollRowToVisible(getSelectionRows()[0]);
}
                }
                updatingSelection = false;
            }
            // setTargets(e.getNewTargets());
        }

}
