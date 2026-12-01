import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_231 {
    
public void propertyChange(PropertyChangeEvent evt) {
        // the project changed
        if (item_0.getPropertyName()
            .equals(z_1.CURRENT_PROJECT_PROPERTY_NAME)) {
            Project data_2 = (Project) item_0.getNewValue();
            if (data_2 != null) {
                y_3.buildTitle(data_2.getName(), null);
                //Designer.TheDesigner.getToDoList().removeAllElements();
                z_4.setCritiquingRoot(data_2);
                // update all panes
                temp_5.getInstance().setTarget(data_2.getInitialTarget());
            }
        }
    }

}
