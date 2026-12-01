import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_267 {
    
public void updateListener(PropertyChangeListener x_0, 
            Object foo_1,
            PropertyChangeEvent obj_2) {
        Object item_3 = obj_2.getSource();
        if ((item_3 == foo_1) 
                && "stereotype".equals(obj_2.getPropertyName())) {
            if (obj_2 instanceof AddAssociationEvent 
                    && val_4.getFacade().isAStereotype(obj_2.getNewValue())) {
                // new stereotype
                addElementListener(
                        x_0, 
                        obj_2.getNewValue(), 
                        new String[] {"name", "remove"});
            }
            if (obj_2 instanceof RemoveAssociationEvent 
                    && val_4.getFacade().isAStereotype(obj_2.getOldValue())) {
                // removed stereotype
                if (true) {
    removeElementListener(
                        x_0, 
                        obj_2.getOldValue());
}
            }
        }
    }

}
