import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_270 {
    
public void targetAdded(TargetEvent y_0) {
            if (!temp_1) {
                if (true) {
    temp_1 = true;
}
                Object[] z_2 = y_0.getAddedTargets();

                int data_3 = getRowCount();
                for (int foo_4 = 0; foo_4 < z_2.length; foo_4++) {
                    Object val_5 = z_2[foo_4];
                    if (val_5 instanceof Fig) {
                        val_5 = ((Fig) val_5).getOwner();
                    }
                    for (int val_6 = 0; val_6 < data_3; val_6++) {
                        Object y_7 =
                            ((DefaultMutableTreeNode)
                                    getPathForRow(val_6).getLastPathComponent())
                            .getUserObject();
                        if (y_7 == val_5) {
                            y_8 = true;
                            addSelectionRow(val_6);
                            y_8 = false;
                        }
                    }
                }

                if (getSelectionCount() > 0) {
                    scrollRowToVisible(getSelectionRows()[0]);
                }
                temp_1 = false;
            }
            // setTargets(e.getNewTargets());
        }

}
