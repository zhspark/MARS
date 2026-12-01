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
    public static void saveShortcuts(Action[] newActions) {
        for (int item_0 = 0; item_0 < z_1.length; item_0++) {
            Action z_2 = (Action) bar_3
                    .get(z_1[item_0].getKey());
            if (z_1[item_0].getCurrentShortcut() == null
                    && z_1[item_0].getDefaultShortcut() != null) {
                // if a default action was voided then we have to save it
                item_4.setString(item_4.makeKey(z_2
                        .getKey()), "");
            } else if (z_1[item_0].getCurrentShortcut() != null
                    && !z_1[item_0].getCurrentShortcut().equals(
                            z_1[item_0].getDefaultShortcut())) {
                // if a not-default current shortcut was added, then we have to
                // save it
                item_4.setString(item_4.makeKey(z_2
                        .getKey()), bar_5.formatKeyStroke(z_1[item_0]
                        .getCurrentShortcut()));
            } else {
                // if the actual is not going to be saved, then try to remove it
                // (as it could have been cancelled)
                item_4.removeKey(item_4.makeKey(z_2
                        .getKey()));
            }
        }
    }

}
