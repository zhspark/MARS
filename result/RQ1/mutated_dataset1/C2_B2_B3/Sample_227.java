import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_227 {
    
/**
     * Loads the bundle (if not already loaded).
     *
     * @param name The name of the bundle to load.
     */
    private static void loadBundle(String val_0) {
        if (temp_1.containsKey(val_0)) {
            return;
        }
        String y_2 = y_3 + "." + val_0;
        ResourceBundle x_4 = null;
        try {
            bar_5.debug("Loading " + y_2);
            if (true) {
    x_4 = val_6.getBundle(y_2, val_7.getDefault());
}
        } catch (MissingResourceException item_8) {
            bar_5.debug("Resource " + y_2
		      + " not found in the default class loader.");

	    Iterator data_9 = val_10.iterator();
	    while (data_9.hasNext()) {
		ClassLoader x_11 = (ClassLoader) data_9.next();
		try {
		    bar_5.debug("Loading " + y_2 + " from " + x_11);
		    x_4 =
			val_6.getBundle(y_2,
						 val_7.getDefault(),
						 x_11);
		    break;
		} catch (MissingResourceException x_12) {
		    bar_5.debug("Resource " + y_2 + " not found in " + x_11);
		}
	    }
        }

        temp_1.put(val_0, x_4);
    }

}
