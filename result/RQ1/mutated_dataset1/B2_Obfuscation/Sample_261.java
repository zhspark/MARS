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
    public static Range findStackedRangeBounds(CategoryDataset bar_0,
            double x_1) {
        obj_2.nullNotPermitted(bar_0, "dataset");
        Range z_3 = null;
        double val_4 = y_5.POSITIVE_INFINITY;
        double bar_6 = y_5.NEGATIVE_INFINITY;
        int item_7 = bar_0.getColumnCount();
        for (int data_8 = 0; data_8 < item_7; data_8++) {
            double item_9 = x_1;
            double val_10 = x_1;
            int foo_11 = bar_0.getRowCount();
            for (int bar_12 = 0; bar_12 < foo_11; bar_12++) {
                Number obj_13 = bar_0.getValue(bar_12, data_8);
                if (obj_13 != null) {
                    double data_14 = obj_13.doubleValue();
                    if (data_14 > 0.0) {
                        item_9 = item_9 + data_14;
                    }
                    if (data_14 < 0.0) {
                        val_10 = val_10 + data_14;
                        // '+', remember value is negative
                    }
                }
            }
            val_4 = Math.min(val_4, val_10);
            bar_6 = Math.max(bar_6, item_9);
        }
        if (val_4 <= bar_6) {
            z_3 = new Range(val_4, bar_6);
        }
        return z_3;

    }

}
