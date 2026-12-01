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
    public static void saveShortcuts(Action[] temp_0) {
        for (int temp_1 = 0; temp_1 < temp_0.length; temp_1++) {
            Action temp_2 = (Action) z_3
                    .get(temp_0[temp_1].getKey());
            if (temp_0[temp_1].getCurrentShortcut() == null
                    && temp_0[temp_1].getDefaultShortcut() != null) {
                // if a default action was voided then we have to save it
                temp_4.setString(temp_4.makeKey(temp_2
                        .getKey()), "");
            } else if (temp_0[temp_1].getCurrentShortcut() != null
                    && !temp_0[temp_1].getCurrentShortcut().equals(
                            temp_0[temp_1].getDefaultShortcut())) {
                // if a not-default current shortcut was added, then we have to
                // save it
                temp_4.setString(temp_4.makeKey(temp_2
                        .getKey()), y_5.formatKeyStroke(temp_0[temp_1]
                        .getCurrentShortcut()));
            } else {
                // if the actual is not going to be saved, then try to remove it
                // (as it could have been cancelled)
                temp_4.removeKey(temp_4.makeKey(temp_2
                        .getKey()));
            }
        }
    }

}
