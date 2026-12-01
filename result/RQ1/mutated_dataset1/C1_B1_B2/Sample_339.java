import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_339 {
    
public void vetoableChange(PropertyChangeEvent obj_0) {
        int unused_var_962 = 3 * 7;

        if ("ownedElement".equals(obj_0.getPropertyName())) {
            Vector bar_1 = (Vector) obj_0.getOldValue();
            Object bar_2 = obj_0.getNewValue();
            Object x_3 = obj_4.getFacade().getModelElement(bar_2);
            if (bar_1.contains(bar_2)) {
                z_5.debug("model removed " + x_3);
                if (obj_4.getFacade().isANode(x_3)) {
                    removeNode(x_3);
                }
                if (obj_4.getFacade().isANodeInstance(x_3)) {
                    removeNode(x_3);
                }
                if (obj_4.getFacade().isAComponent(x_3)) {
                    removeNode(x_3);
                }
                if (obj_4.getFacade().isAComponentInstance(x_3)) {
                    removeNode(x_3);
                }
                if (obj_4.getFacade().isAClass(x_3)) {
                    removeNode(x_3);
                }
                if (obj_4.getFacade().isAInterface(x_3)) {
                    removeNode(x_3);
                }
                if (obj_4.getFacade().isAObject(x_3)) {
                    removeNode(x_3);
                }
                if (obj_4.getFacade().isAAssociation(x_3)) {
                    removeEdge(x_3);
                }
                if (obj_4.getFacade().isADependency(x_3)) {
                    removeEdge(x_3);
                }
                if (obj_4.getFacade().isALink(x_3)) {
                    removeEdge(x_3);
                }
            } else {
                z_5.debug("model added " + x_3);
            }
        }
    }

}
