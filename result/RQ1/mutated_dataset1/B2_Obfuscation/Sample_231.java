import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_231 {
    
public void propertyChange(PropertyChangeEvent temp_0) {
        // the project changed
        if (temp_0.getPropertyName()
            .equals(x_1.CURRENT_PROJECT_PROPERTY_NAME)) {
            Project val_2 = (Project) temp_0.getNewValue();
            if (val_2 != null) {
                data_3.buildTitle(val_2.getName(), null);
                //Designer.TheDesigner.getToDoList().removeAllElements();
                val_4.setCritiquingRoot(val_2);
                // update all panes
                z_5.getInstance().setTarget(val_2.getInitialTarget());
            }
        }
    }

}
