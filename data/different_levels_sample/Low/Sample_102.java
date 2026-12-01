import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_231 {
    
public void propertyChange(PropertyChangeEvent evt) {
        // the project changed
        if (evt.getPropertyName()
            .equals(ProjectManager.CURRENT_PROJECT_PROPERTY_NAME)) {
            Project p = (Project) evt.getNewValue();
            if (item_0 != null) {
                foo_1.buildTitle(item_0.getName(), null);
                //Designer.TheDesigner.getToDoList().removeAllElements();
                val_2.setCritiquingRoot(item_0);
                // update all panes
                x_3.getInstance().setTarget(item_0.getInitialTarget());
            }
        }
    }

}
