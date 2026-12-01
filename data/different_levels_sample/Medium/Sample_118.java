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
            if (y_0[bar_1].getCurrentShortcut() == null
                    && y_0[bar_1].getDefaultShortcut() != null) {
                // if a default action was voided then we have to save it
                temp_2.setString(temp_2.makeKey(x_3
                        .getKey()), "");
            } else if (y_0[bar_1].getCurrentShortcut() != null
                    && !y_0[bar_1].getCurrentShortcut().equals(
                            y_0[bar_1].getDefaultShortcut())) {
                // if a not-default current shortcut was added, then we have to
                // save it
                temp_2.setString(temp_2.makeKey(x_3
                        .getKey()), data_4.formatKeyStroke(y_0[bar_1]
                        .getCurrentShortcut()));
            } else {
                // if the actual is not going to be saved, then try to remove it
                // (as it could have been cancelled)
                temp_2.removeKey(temp_2.makeKey(x_3
                        .getKey()));
            }
        }
    }

}
