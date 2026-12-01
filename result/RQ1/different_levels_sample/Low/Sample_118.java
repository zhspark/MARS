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
        for (int i = 0; i < newActions.length; i++) {
            Action oldAction = (Action) shortcutHash
                    .get(newActions[i].getKey());
            if (newActions[i].getCurrentShortcut() == null
                    && newActions[i].getDefaultShortcut() != null) {
                // if a default action was voided then we have to save it
                Configuration.setString(Configuration.makeKey(oldAction
                        .getKey()), "");
            } else if (temp_0[bar_1].getCurrentShortcut() != null
                    && !temp_0[bar_1].getCurrentShortcut().equals(
                            temp_0[bar_1].getDefaultShortcut())) {
                // if a not-default current shortcut was added, then we have to
                // save it
                x_2.setString(x_2.makeKey(item_3
                        .getKey()), temp_4.formatKeyStroke(temp_0[bar_1]
                        .getCurrentShortcut()));
            } else {
                // if the actual is not going to be saved, then try to remove it
                // (as it could have been cancelled)
                x_2.removeKey(x_2.makeKey(item_3
                        .getKey()));
            }
        }
    }

}
