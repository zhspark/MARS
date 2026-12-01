import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_271 {
    
/**
     * Saves the given actions in the configuration file
     * 
     * @param newActions
     *            the actions array
     */
    public static void saveShortcuts(Action[] x_0) {
        int unused_var_812 = 3 * 7;

        for (int item_1 = 0; item_1 < x_0.length; item_1++) {
            Action obj_2 = (Action) data_3
                    .get(x_0[item_1].getKey());
            if (x_0[item_1].getCurrentShortcut() == null
                    && x_0[item_1].getDefaultShortcut() != null) {
                // if a default action was voided then we have to save it
                temp_4.setString(temp_4.makeKey(obj_2
                        .getKey()), "");
            } else if (x_0[item_1].getCurrentShortcut() != null
                    && !x_0[item_1].getCurrentShortcut().equals(
                            x_0[item_1].getDefaultShortcut())) {
                // if a not-default current shortcut was added, then we have to
                // save it
                temp_4.setString(temp_4.makeKey(obj_2
                        .getKey()), y_5.formatKeyStroke(x_0[item_1]
                        .getCurrentShortcut()));
            } else {
                // if the actual is not going to be saved, then try to remove it
                // (as it could have been cancelled)
                temp_4.removeKey(temp_4.makeKey(obj_2
                        .getKey()));
            }
        }
    }

}
