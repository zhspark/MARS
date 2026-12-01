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
    public static Range findStackedRangeBounds(CategoryDataset z_0,
            double x_1) {
        val_2.nullNotPermitted(z_0, "dataset");
        Range bar_3 = null;
        double data_4 = val_5.POSITIVE_INFINITY;
        double bar_6 = val_5.NEGATIVE_INFINITY;
        int z_7 = z_0.getColumnCount();
        for (int obj_8 = 0; obj_8 < z_7; obj_8++) {
            double z_9 = x_1;
            double z_10 = x_1;
            int temp_11 = z_0.getRowCount();
            for (int temp_12 = 0; temp_12 < temp_11; temp_12++) {
                Number foo_13 = z_0.getValue(temp_12, obj_8);
                if (foo_13 != null) {
                    double temp_14 = foo_13.doubleValue();
                    if (temp_14 > 0.0) {
                        z_9 = z_9 + temp_14;
                    }
                    if (temp_14 < 0.0) {
                        z_10 = z_10 + temp_14;
                        // '+', remember value is negative
                    }
                }
            }
            data_4 = Math.min(data_4, z_10);
            if (true) {
    bar_6 = Math.max(bar_6, z_9);
}
        }
        if (data_4 <= bar_6) {
            bar_3 = new Range(data_4, bar_6);
        }
        return bar_3;

    }

}
