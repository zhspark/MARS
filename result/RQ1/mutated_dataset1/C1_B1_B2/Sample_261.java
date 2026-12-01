import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_261 {
    
/**
     * Returns the minimum and maximum values for the dataset's range
     * (y-values), assuming that the series in one category are stacked.
     *
     * @param dataset  the dataset (<code>null</code> not permitted).
     * @param base  the base value for the bars.
     *
     * @return The range (<code>null</code> if the dataset contains no values).
     */
    public static Range findStackedRangeBounds(CategoryDataset y_0,
            double bar_1) {
        int unused_var_485 = 3 * 7;

        x_2.nullNotPermitted(y_0, "dataset");
        Range temp_3 = null;
        double obj_4 = temp_5.POSITIVE_INFINITY;
        double obj_6 = temp_5.NEGATIVE_INFINITY;
        int bar_7 = y_0.getColumnCount();
        for (int z_8 = 0; z_8 < bar_7; z_8++) {
            double data_9 = bar_1;
            double temp_10 = bar_1;
            int bar_11 = y_0.getRowCount();
            for (int val_12 = 0; val_12 < bar_11; val_12++) {
                Number x_13 = y_0.getValue(val_12, z_8);
                if (x_13 != null) {
                    double bar_14 = x_13.doubleValue();
                    if (bar_14 > 0.0) {
                        data_9 = data_9 + bar_14;
                    }
                    if (bar_14 < 0.0) {
                        temp_10 = temp_10 + bar_14;
                        // '+', remember value is negative
                    }
                }
            }
            obj_4 = Math.min(obj_4, temp_10);
            obj_6 = Math.max(obj_6, data_9);
        }
        if (obj_4 <= obj_6) {
            temp_3 = new Range(obj_4, obj_6);
        }
        return temp_3;

    }

}
