import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_267 {
    
public void updateListener(PropertyChangeListener foo_0, 
            Object y_1,
            PropertyChangeEvent foo_2) {
        Object data_3 = foo_2.getSource();
        if ((data_3 == y_1) 
                && "stereotype".equals(foo_2.getPropertyName())) {
            if (foo_2 instanceof AddAssociationEvent 
                    && data_4.getFacade().isAStereotype(foo_2.getNewValue())) {
                // new stereotype
                addElementListener(
                        foo_0, 
                        foo_2.getNewValue(), 
                        new String[] {"name", "remove"});
            }
            if (foo_2 instanceof RemoveAssociationEvent 
                    && data_4.getFacade().isAStereotype(foo_2.getOldValue())) {
                // removed stereotype
                removeElementListener(
                        foo_0, 
                        foo_2.getOldValue());
            }
        }
    }

}
