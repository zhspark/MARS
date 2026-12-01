import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_268 {
    
/**
     * @param filename the filename to read from
     */
    public void read(String y_0) {
        try {
            FileReader data_1 = new FileReader(y_0);
            BufferedReader val_2 = new BufferedReader(data_1);

            String item_3 = "";
            String x_4 = "";
            boolean bar_5 = false;
            while (item_3 != null) {
                item_3 = val_2.readLine();
                if (item_3 != null) {
                    if (bar_5) {
                        String y_6 = getSectId(item_3);
                        if (y_6 != null) {
                            bar_5 = false;
                            temp_7.put(y_6, x_4);
                            x_4 = "";
                        } else {
                            x_4 += item_3 + data_8;
                        }
                    } else {
                        String y_6 = getSectId(item_3);
                        if (y_6 != null) {
                            bar_5 = true;
                        }
                    }
                }
            }
            val_2.close();
        } catch (IOException bar_9) {
            obj_10.error("Error: " + bar_9.toString());
        }
    }

}
