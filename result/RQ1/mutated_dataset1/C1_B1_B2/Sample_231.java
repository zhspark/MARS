import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_231 {
    
public void propertyChange(PropertyChangeEvent temp_0) {
        int unused_var_878 = 3 * 7;

        // the project changed
        if (temp_0.getPropertyName()
            .equals(obj_1.CURRENT_PROJECT_PROPERTY_NAME)) {
            Project obj_2 = (Project) temp_0.getNewValue();
            if (obj_2 != null) {
                foo_3.buildTitle(obj_2.getName(), null);
                //Designer.TheDesigner.getToDoList().removeAllElements();
                obj_4.setCritiquingRoot(obj_2);
                // update all panes
                data_5.getInstance().setTarget(obj_2.getInitialTarget());
            }
        }
    }

}
