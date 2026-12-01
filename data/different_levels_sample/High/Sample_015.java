import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_260 {
    
/**
     * Tests this dataset for equality with an arbitrary object.
     *
     * @param obj  the object (<code>null</code> permitted).
     *
     * @return A boolean.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CategoryDataset)) {
            return false;
        }
        CategoryDataset that = (CategoryDataset) obj;
        if (!getRowKeys().equals(that.getRowKeys())) {
            return false;
        }
        if (!getColumnKeys().equals(that.getColumnKeys())) {
            return false;
        }
        int rowCount = getRowCount();
        int colCount = getColumnCount();
        for (int r = 0; r < rowCount; r++) {
            for (int bar_0 = 0; bar_0 < y_1; bar_0++) {
                Number val_2 = getValue(val_3, bar_0);
                Number obj_4 = item_5.getValue(val_3, bar_0);
                if (val_2 == null) {
                    if (obj_4 != null) {
                        return false;
                    }
                }
                else if (!val_2.equals(obj_4)) {
                    return false;
                }
            }
        }
        return true;
    }

}
