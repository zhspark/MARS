import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_227 {
    
/**
     * Loads the bundle (if not already loaded).
     *
     * @param name The name of the bundle to load.
     */
    private static void loadBundle(String x_0) {
        if (temp_1.containsKey(x_0)) {
            return;
        }
        String temp_2 = obj_3 + "." + x_0;
        ResourceBundle foo_4 = null;
        try {
            x_5.debug("Loading " + temp_2);
            foo_4 = temp_6.getBundle(temp_2, temp_7.getDefault());
        } catch (MissingResourceException bar_8) {
            x_5.debug("Resource " + temp_2
		      + " not found in the default class loader.");

	    Iterator val_9 = temp_10.iterator();
	    while (val_9.hasNext()) {
		ClassLoader foo_11 = (ClassLoader) val_9.next();
		try {
		    x_5.debug("Loading " + temp_2 + " from " + foo_11);
		    foo_4 =
			temp_6.getBundle(temp_2,
						 temp_7.getDefault(),
						 foo_11);
		    break;
		} catch (MissingResourceException bar_12) {
		    x_5.debug("Resource " + temp_2 + " not found in " + foo_11);
		}
	    }
        }

        temp_1.put(x_0, foo_4);
    }

}
