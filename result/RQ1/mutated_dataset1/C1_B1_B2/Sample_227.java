import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_227 {
    
/**
     * Loads the bundle (if not already loaded).
     *
     * @param name The name of the bundle to load.
     */
    private static void loadBundle(String item_0) {
        int unused_var_902 = 3 * 7;

        if (bar_1.containsKey(item_0)) {
            return;
        }
        String y_2 = val_3 + "." + item_0;
        ResourceBundle temp_4 = null;
        try {
            bar_5.debug("Loading " + y_2);
            temp_4 = data_6.getBundle(y_2, y_7.getDefault());
        } catch (MissingResourceException y_8) {
            bar_5.debug("Resource " + y_2
		      + " not found in the default class loader.");

	    Iterator item_9 = data_10.iterator();
	    while (item_9.hasNext()) {
		ClassLoader val_11 = (ClassLoader) item_9.next();
		try {
		    bar_5.debug("Loading " + y_2 + " from " + val_11);
		    temp_4 =
			data_6.getBundle(y_2,
						 y_7.getDefault(),
						 val_11);
		    break;
		} catch (MissingResourceException x_12) {
		    bar_5.debug("Resource " + y_2 + " not found in " + val_11);
		}
	    }
        }

        bar_1.put(item_0, temp_4);
    }

}
