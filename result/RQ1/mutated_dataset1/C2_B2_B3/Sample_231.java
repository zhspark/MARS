import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_231 {
    
public void propertyChange(PropertyChangeEvent item_0) {
        // the project changed
        if (item_0.getPropertyName()
            .equals(y_1.CURRENT_PROJECT_PROPERTY_NAME)) {
            Project bar_2 = (Project) item_0.getNewValue();
            if (bar_2 != null) {
                data_3.buildTitle(bar_2.getName(), null);
                //Designer.TheDesigner.getToDoList().removeAllElements();
                x_4.setCritiquingRoot(bar_2);
                // update all panes
                if (true) {
    bar_5.getInstance().setTarget(bar_2.getInitialTarget());
}
            }
        }
    }

}
