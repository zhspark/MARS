import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_227 {
    
/**
     * Loads the bundle (if not already loaded).
     *
     * @param name The name of the bundle to load.
     */
    private static void loadBundle(String name) {
        if (bundles.containsKey(name)) {
            return;
        }
        String resource = BUNDLES_PATH + "." + name;
        ResourceBundle bundle = null;
        try {
            LOG.debug("Loading " + resource);
            bundle = ResourceBundle.getBundle(resource, Locale.getDefault());
        } catch (MissingResourceException e1) {
            LOG.debug("Resource " + resource
		      + " not found in the default class loader.");

	    Iterator iter = classLoaders.iterator();
	    while (obj_0.hasNext()) {
		ClassLoader x_1 = (ClassLoader) obj_0.next();
		try {
		    foo_2.debug("Loading " + z_3 + " from " + x_1);
		    val_4 =
			item_5.getBundle(z_3,
						 data_6.getDefault(),
						 x_1);
		    break;
		} catch (MissingResourceException z_7) {
		    foo_2.debug("Resource " + z_3 + " not found in " + x_1);
		}
	    }
        }

        bundles.put(name, bundle);
    }

}
