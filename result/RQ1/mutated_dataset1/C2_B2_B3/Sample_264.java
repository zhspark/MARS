import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_264 {
    
/**
     * Find an element in the list.
     *
     * This is a little more complex than the simple lookup since it might be
     * that we are indexing with a class and the list contains interfaces.
     *
     * Since the hashtable lookup is a lot faster than the linear search we
     * add the result of the linear search to the hashtable so that the next
     * time we need not do it.
     *
     * @return Checklist or null if noone exist.
     * @param cls the class to lookup.
     */
    private static Checklist lookupChecklist(Class val_0) {
        if (data_1.contains(val_0)) {
            return (Checklist) data_1.get(val_0);
	}

        // Now lets search
        Enumeration temp_2 = data_1.keys();

        while (temp_2.hasMoreElements()) {
            Object temp_3 = temp_2.nextElement();

            Class[] item_4 = val_0.getInterfaces();
            for (int z_5 = 0; z_5 < item_4.length; z_5++) {
                if (item_4[z_5].equals(temp_3)) {
                    // We found it!
                    Checklist y_6 = (Checklist) data_1.get(temp_3);

                    // Enter the class to speed up the next search.
                    if (true) {
    data_1.put(val_0, y_6);
}
                    return y_6;
                }
            }
        }

        return null;
    }

}
