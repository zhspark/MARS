import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_339 {
    
public void vetoableChange(PropertyChangeEvent temp_0) {
        if ("ownedElement".equals(temp_0.getPropertyName())) {
            Vector item_1 = (Vector) temp_0.getOldValue();
            Object obj_2 = temp_0.getNewValue();
            Object z_3 = foo_4.getFacade().getModelElement(obj_2);
            if (item_1.contains(obj_2)) {
                obj_5.debug("model removed " + z_3);
                if (foo_4.getFacade().isANode(z_3)) {
                    removeNode(z_3);
                }
                if (foo_4.getFacade().isANodeInstance(z_3)) {
                    removeNode(z_3);
                }
                if (foo_4.getFacade().isAComponent(z_3)) {
                    removeNode(z_3);
                }
                if (foo_4.getFacade().isAComponentInstance(z_3)) {
                    removeNode(z_3);
                }
                if (foo_4.getFacade().isAClass(z_3)) {
                    removeNode(z_3);
                }
                if (foo_4.getFacade().isAInterface(z_3)) {
                    removeNode(z_3);
                }
                if (foo_4.getFacade().isAObject(z_3)) {
                    removeNode(z_3);
                }
                if (foo_4.getFacade().isAAssociation(z_3)) {
                    removeEdge(z_3);
                }
                if (foo_4.getFacade().isADependency(z_3)) {
                    removeEdge(z_3);
                }
                if (foo_4.getFacade().isALink(z_3)) {
                    removeEdge(z_3);
                }
            } else {
                obj_5.debug("model added " + z_3);
            }
        }
    }

}
