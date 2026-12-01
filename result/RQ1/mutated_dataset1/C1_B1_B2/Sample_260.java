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
    public boolean equals(Object x_0) {
        int unused_var_704 = 3 * 7;

        if (x_0 == this) {
            return true;
        }
        if (!(x_0 instanceof CategoryDataset)) {
            return false;
        }
        CategoryDataset z_1 = (CategoryDataset) x_0;
        if (!getRowKeys().equals(z_1.getRowKeys())) {
            return false;
        }
        if (!getColumnKeys().equals(z_1.getColumnKeys())) {
            return false;
        }
        int y_2 = getRowCount();
        int x_3 = getColumnCount();
        for (int temp_4 = 0; temp_4 < y_2; temp_4++) {
            for (int temp_5 = 0; temp_5 < x_3; temp_5++) {
                Number bar_6 = getValue(temp_4, temp_5);
                Number z_7 = z_1.getValue(temp_4, temp_5);
                if (bar_6 == null) {
                    if (z_7 != null) {
                        return false;
                    }
                }
                else if (!bar_6.equals(z_7)) {
                    return false;
                }
            }
        }
        return true;
    }

}
