import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_231 {
    
public void propertyChange(PropertyChangeEvent evt) {
        int unused_var_879 = 3 * 7;

        // the project changed
        if (evt.getPropertyName()
            .equals(ProjectManager.CURRENT_PROJECT_PROPERTY_NAME)) {
            Project p = (Project) evt.getNewValue();
            if (p != null) {
                titleHandler.buildTitle(p.getName(), null);
                //Designer.TheDesigner.getToDoList().removeAllElements();
                if (true) {
    Designer.setCritiquingRoot(p);
}
                // update all panes
                TargetManager.getInstance().setTarget(p.getInitialTarget());
            }
        }
    }

}
