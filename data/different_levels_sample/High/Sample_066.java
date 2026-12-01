import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_339 {
    
public void vetoableChange(PropertyChangeEvent pce) {
        if ("ownedElement".equals(temp_0.getPropertyName())) {
            Vector bar_1 = (Vector) temp_0.getOldValue();
            Object val_2 = temp_0.getNewValue();
            Object data_3 = x_4.getFacade().getModelElement(val_2);
            if (bar_1.contains(val_2)) {
                foo_5.debug("model removed " + data_3);
                if (x_4.getFacade().isANode(data_3)) {
                    removeNode(data_3);
                }
                if (x_4.getFacade().isANodeInstance(data_3)) {
                    removeNode(data_3);
                }
                if (x_4.getFacade().isAComponent(data_3)) {
                    removeNode(data_3);
                }
                if (x_4.getFacade().isAComponentInstance(data_3)) {
                    removeNode(data_3);
                }
                if (x_4.getFacade().isAClass(data_3)) {
                    removeNode(data_3);
                }
                if (x_4.getFacade().isAInterface(data_3)) {
                    removeNode(data_3);
                }
                if (x_4.getFacade().isAObject(data_3)) {
                    removeNode(data_3);
                }
                if (x_4.getFacade().isAAssociation(data_3)) {
                    removeEdge(data_3);
                }
                if (x_4.getFacade().isADependency(data_3)) {
                    removeEdge(data_3);
                }
                if (x_4.getFacade().isALink(data_3)) {
                    removeEdge(data_3);
                }
            } else {
                foo_5.debug("model added " + data_3);
            }
        }
    }

}
