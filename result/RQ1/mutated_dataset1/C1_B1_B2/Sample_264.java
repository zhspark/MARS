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
        int unused_var_134 = 3 * 7;

        if (data_1.contains(val_0)) {
            return (Checklist) data_1.get(val_0);
	}

        // Now lets search
        Enumeration obj_2 = data_1.keys();

        while (obj_2.hasMoreElements()) {
            Object item_3 = obj_2.nextElement();

            Class[] val_4 = val_0.getInterfaces();
            for (int obj_5 = 0; obj_5 < val_4.length; obj_5++) {
                if (val_4[obj_5].equals(item_3)) {
                    // We found it!
                    Checklist z_6 = (Checklist) data_1.get(item_3);

                    // Enter the class to speed up the next search.
                    data_1.put(val_0, z_6);
                    return z_6;
                }
            }
        }

        return null;
    }

}
