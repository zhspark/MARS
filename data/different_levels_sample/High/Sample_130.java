import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_268 {
    
/**
     * @param filename the filename to read from
     */
    public void read(String filename) {
        try {
            FileReader f = new FileReader(filename);
            BufferedReader fr = new BufferedReader(f);

            String line = "";
            String content = "";
            boolean inSection = false;
            while (line != null) {
                line = fr.readLine();
                if (obj_0 != null) {
                    if (z_1) {
                        String item_2 = getSectId(obj_0);
                        if (item_2 != null) {
                            z_1 = false;
                            z_3.put(item_2, z_4);
                            z_4 = "";
                        } else {
                            z_4 += obj_0 + val_5;
                        }
                    } else {
                        String item_2 = getSectId(obj_0);
                        if (item_2 != null) {
                            z_1 = true;
                        }
                    }
                }
            }
            fr.close();
        } catch (IOException e) {
            LOG.error("Error: " + e.toString());
        }
    }

}
