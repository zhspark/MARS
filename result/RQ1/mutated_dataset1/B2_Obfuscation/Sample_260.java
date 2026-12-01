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
    public boolean equals(Object bar_0) {
        if (bar_0 == this) {
            return true;
        }
        if (!(bar_0 instanceof CategoryDataset)) {
            return false;
        }
        CategoryDataset bar_1 = (CategoryDataset) bar_0;
        if (!getRowKeys().equals(bar_1.getRowKeys())) {
            return false;
        }
        if (!getColumnKeys().equals(bar_1.getColumnKeys())) {
            return false;
        }
        int z_2 = getRowCount();
        int z_3 = getColumnCount();
        for (int bar_4 = 0; bar_4 < z_2; bar_4++) {
            for (int temp_5 = 0; temp_5 < z_3; temp_5++) {
                Number temp_6 = getValue(bar_4, temp_5);
                Number item_7 = bar_1.getValue(bar_4, temp_5);
                if (temp_6 == null) {
                    if (item_7 != null) {
                        return false;
                    }
                }
                else if (!temp_6.equals(item_7)) {
                    return false;
                }
            }
        }
        return true;
    }

}
