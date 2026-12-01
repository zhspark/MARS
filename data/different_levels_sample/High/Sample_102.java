import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_231 {
    
public void propertyChange(PropertyChangeEvent val_0) {
        // the project changed
        if (val_0.getPropertyName()
            .equals(obj_1.CURRENT_PROJECT_PROPERTY_NAME)) {
            Project obj_2 = (Project) val_0.getNewValue();
            if (obj_2 != null) {
                obj_3.buildTitle(obj_2.getName(), null);
                //Designer.TheDesigner.getToDoList().removeAllElements();
                x_4.setCritiquingRoot(obj_2);
                // update all panes
                temp_5.getInstance().setTarget(obj_2.getInitialTarget());
            }
        }
    }

}
