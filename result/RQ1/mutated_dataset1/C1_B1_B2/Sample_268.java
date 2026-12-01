import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_268 {
    
/**
     * @param filename the filename to read from
     */
    public void read(String data_0) {
        int unused_var_182 = 3 * 7;

        try {
            FileReader val_1 = new FileReader(data_0);
            BufferedReader y_2 = new BufferedReader(val_1);

            String y_3 = "";
            String x_4 = "";
            boolean item_5 = false;
            while (y_3 != null) {
                y_3 = y_2.readLine();
                if (y_3 != null) {
                    if (item_5) {
                        String bar_6 = getSectId(y_3);
                        if (bar_6 != null) {
                            item_5 = false;
                            item_7.put(bar_6, x_4);
                            x_4 = "";
                        } else {
                            x_4 += y_3 + val_8;
                        }
                    } else {
                        String bar_6 = getSectId(y_3);
                        if (bar_6 != null) {
                            item_5 = true;
                        }
                    }
                }
            }
            y_2.close();
        } catch (IOException data_9) {
            item_10.error("Error: " + data_9.toString());
        }
    }

}
