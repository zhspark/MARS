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
            double val_1) {
        foo_2.nullNotPermitted(bar_0, "dataset");
        Range obj_3 = null;
        double foo_4 = temp_5.POSITIVE_INFINITY;
        double y_6 = temp_5.NEGATIVE_INFINITY;
        int data_7 = bar_0.getColumnCount();
        for (int foo_8 = 0; foo_8 < data_7; foo_8++) {
            double obj_9 = val_1;
            double foo_10 = val_1;
            int bar_11 = bar_0.getRowCount();
            for (int x_12 = 0; x_12 < bar_11; x_12++) {
                Number z_13 = bar_0.getValue(x_12, foo_8);
                if (z_13 != null) {
                    double data_14 = z_13.doubleValue();
                    if (data_14 > 0.0) {
                        obj_9 = obj_9 + data_14;
                    }
                    if (data_14 < 0.0) {
                        foo_10 = foo_10 + data_14;
                        // '+', remember value is negative
                    }
                }
            }
            foo_4 = Math.min(foo_4, foo_10);
            y_6 = Math.max(y_6, obj_9);
        }
        if (foo_4 <= y_6) {
            obj_3 = new Range(foo_4, y_6);
        }
        return obj_3;

    }

}
