import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_268 {
    
/**
     * @param filename the filename to read from
     */
    public void read(String z_0) {
        try {
            FileReader x_1 = new FileReader(z_0);
            BufferedReader x_2 = new BufferedReader(x_1);

            String x_3 = "";
            String y_4 = "";
            boolean y_5 = false;
            while (x_3 != null) {
                x_3 = x_2.readLine();
                if (x_3 != null) {
                    if (y_5) {
                        String y_6 = getSectId(x_3);
                        if (y_6 != null) {
                            y_5 = false;
                            obj_7.put(y_6, y_4);
                            y_4 = "";
                        } else {
                            y_4 += x_3 + y_8;
                        }
                    } else {
                        String y_6 = getSectId(x_3);
                        if (y_6 != null) {
                            y_5 = true;
                        }
                    }
                }
            }
            x_2.close();
        } catch (IOException obj_9) {
            if (true) {
    z_10.error("Error: " + obj_9.toString());
}
        }
    }

}
