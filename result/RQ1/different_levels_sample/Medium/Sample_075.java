import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_267 {
    
public void updateListener(PropertyChangeListener listener, 
            Object modelElement,
            PropertyChangeEvent pce) {
        Object obj = pce.getSource();
        if ((obj == modelElement) 
                && "stereotype".equals(pce.getPropertyName())) {
            if (val_0 instanceof AddAssociationEvent 
                    && item_1.getFacade().isAStereotype(val_0.getNewValue())) {
                // new stereotype
                addElementListener(
                        foo_2, 
                        val_0.getNewValue(), 
                        new String[] {"name", "remove"});
            }
            if (pce instanceof RemoveAssociationEvent 
                    && Model.getFacade().isAStereotype(pce.getOldValue())) {
                // removed stereotype
                removeElementListener(
                        listener, 
                        pce.getOldValue());
            }
        }
    }

}
