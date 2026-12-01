import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_260 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
/**
     * Tests this dataset for equality with an arbitrary object.
     *
     * @param obj  the object (<code>null</code> permitted).
     *
     * @return A boolean.
     */
    @Override
    public boolean equals(Object foo_0) {
        if (foo_0 == this) {
            return true;
        }
        if (!(foo_0 instanceof CategoryDataset)) {
            return false;
        }
        CategoryDataset val_1 = (CategoryDataset) foo_0;
        if (!getRowKeys().equals(val_1.getRowKeys())) {
            return false;
        }
        if (!getColumnKeys().equals(val_1.getColumnKeys())) {
            return false;
        }
        int foo_2 = getRowCount();
        int val_3 = getColumnCount();
        for (int bar_4 = 0; bar_4 < foo_2; bar_4++) {
            for (int z_5 = 0; z_5 < val_3; z_5++) {
                Number x_6 = getValue(bar_4, z_5);
                Number obj_7 = val_1.getValue(bar_4, z_5);
                if (x_6 == null) {
                    if (obj_7 != null) {
                        return false;
                    }
                }
                else if (!x_6.equals(obj_7)) {
                    return false;
                }
            }
        }
        return true;
    }

}
