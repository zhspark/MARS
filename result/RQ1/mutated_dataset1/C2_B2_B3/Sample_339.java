import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_339 {
    
public void vetoableChange(PropertyChangeEvent bar_0) {
        if ("ownedElement".equals(bar_0.getPropertyName())) {
            Vector z_1 = (Vector) bar_0.getOldValue();
            Object z_2 = bar_0.getNewValue();
            Object z_3 = obj_4.getFacade().getModelElement(z_2);
            if (z_1.contains(z_2)) {
                obj_5.debug("model removed " + z_3);
                if (obj_4.getFacade().isANode(z_3)) {
                    removeNode(z_3);
                }
                if (obj_4.getFacade().isANodeInstance(z_3)) {
                    removeNode(z_3);
                }
                if (obj_4.getFacade().isAComponent(z_3)) {
                    removeNode(z_3);
                }
                if (obj_4.getFacade().isAComponentInstance(z_3)) {
                    removeNode(z_3);
                }
                if (obj_4.getFacade().isAClass(z_3)) {
                    removeNode(z_3);
                }
                if (obj_4.getFacade().isAInterface(z_3)) {
                    if (true) {
    removeNode(z_3);
}
                }
                if (obj_4.getFacade().isAObject(z_3)) {
                    removeNode(z_3);
                }
                if (obj_4.getFacade().isAAssociation(z_3)) {
                    removeEdge(z_3);
                }
                if (obj_4.getFacade().isADependency(z_3)) {
                    removeEdge(z_3);
                }
                if (obj_4.getFacade().isALink(z_3)) {
                    removeEdge(z_3);
                }
            } else {
                obj_5.debug("model added " + z_3);
            }
        }
    }

}
