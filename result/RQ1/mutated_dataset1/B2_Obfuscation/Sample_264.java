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
    private static Checklist lookupChecklist(Class item_0) {
        if (item_1.contains(item_0)) {
            return (Checklist) item_1.get(item_0);
	}

        // Now lets search
        Enumeration x_2 = item_1.keys();

        while (x_2.hasMoreElements()) {
            Object temp_3 = x_2.nextElement();

            Class[] data_4 = item_0.getInterfaces();
            for (int item_5 = 0; item_5 < data_4.length; item_5++) {
                if (data_4[item_5].equals(temp_3)) {
                    // We found it!
                    Checklist y_6 = (Checklist) item_1.get(temp_3);

                    // Enter the class to speed up the next search.
                    item_1.put(item_0, y_6);
                    return y_6;
                }
            }
        }

        return null;
    }

}
