import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_267 {
    
public void updateListener(PropertyChangeListener bar_0, 
            Object val_1,
            PropertyChangeEvent data_2) {
        int unused_var_821 = 3 * 7;

        Object z_3 = data_2.getSource();
        if ((z_3 == val_1) 
                && "stereotype".equals(data_2.getPropertyName())) {
            if (data_2 instanceof AddAssociationEvent 
                    && z_4.getFacade().isAStereotype(data_2.getNewValue())) {
                // new stereotype
                addElementListener(
                        bar_0, 
                        data_2.getNewValue(), 
                        new String[] {"name", "remove"});
            }
            if (data_2 instanceof RemoveAssociationEvent 
                    && z_4.getFacade().isAStereotype(data_2.getOldValue())) {
                // removed stereotype
                removeElementListener(
                        bar_0, 
                        data_2.getOldValue());
            }
        }
    }

}
