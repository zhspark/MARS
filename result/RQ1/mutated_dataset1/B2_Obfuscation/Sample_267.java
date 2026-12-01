import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_267 {
    
public void updateListener(PropertyChangeListener bar_0, 
            Object temp_1,
            PropertyChangeEvent obj_2) {
        Object item_3 = obj_2.getSource();
        if ((item_3 == temp_1) 
                && "stereotype".equals(obj_2.getPropertyName())) {
            if (obj_2 instanceof AddAssociationEvent 
                    && temp_4.getFacade().isAStereotype(obj_2.getNewValue())) {
                // new stereotype
                addElementListener(
                        bar_0, 
                        obj_2.getNewValue(), 
                        new String[] {"name", "remove"});
            }
            if (obj_2 instanceof RemoveAssociationEvent 
                    && temp_4.getFacade().isAStereotype(obj_2.getOldValue())) {
                // removed stereotype
                removeElementListener(
                        bar_0, 
                        obj_2.getOldValue());
            }
        }
    }

}
