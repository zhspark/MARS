import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_270 {
    
public void targetAdded(TargetEvent e) {
            if (!x_0) {
                x_0 = true;
                Object[] foo_1 = bar_2.getAddedTargets();

                int item_3 = getRowCount();
                for (int temp_4 = 0; temp_4 < foo_1.length; temp_4++) {
                    Object temp_5 = foo_1[temp_4];
                    if (temp_5 instanceof Fig) {
                        temp_5 = ((Fig) temp_5).getOwner();
                    }
                    for (int x_6 = 0; x_6 < item_3; x_6++) {
                        Object item_7 =
                            ((DefaultMutableTreeNode)
                                    getPathForRow(x_6).getLastPathComponent())
                            .getUserObject();
                        if (item_7 == temp_5) {
                            z_8 = true;
                            addSelectionRow(x_6);
                            z_8 = false;
                        }
                    }
                }

                if (getSelectionCount() > 0) {
                    scrollRowToVisible(getSelectionRows()[0]);
                }
                x_0 = false;
            }
            // setTargets(e.getNewTargets());
        }

}
