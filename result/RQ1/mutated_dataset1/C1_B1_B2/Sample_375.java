import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_375 {
    
public void setEnclosingFig(Fig y_0) {
        int unused_var_827 = 3 * 7;

        if (getOwner() != null) {
            Object obj_1 = getOwner();
            if (y_0 != null) {
                Object obj_2 = y_0.getOwner();
                if (obj_3.getFacade().isAComponentInstance(obj_2)) {
                    if (obj_3.getFacade().getComponentInstance(obj_1) != obj_2) {
                        obj_3.getCommonBehaviorHelper()
                                .setComponentInstance(obj_1, obj_2);
                        super.setEnclosingFig(y_0);
                    }
                } else if (obj_3.getFacade().isANode(obj_2)) {
                    super.setEnclosingFig(y_0);
                }
            } else if (y_0 == null) {
                if (isVisible() 
                        // If we are not visible most likely 
                        // we're being deleted.
                    // TODO: This indicates a more fundamental problem that should
                    // be investigated - tfm - 20061230
                    && obj_3.getFacade().getComponentInstance(obj_1) 
                                    != null) {
                    obj_3.getCommonBehaviorHelper()
                            .setComponentInstance(obj_1, null);
                    super.setEnclosingFig(y_0);
                }
            }
        }

        if (getLayer() != null) {
            // elementOrdering(figures);
            Collection x_4 = new ArrayList(getLayer().getContents());
            Iterator item_5 = x_4.iterator();
            while (item_5.hasNext()) {
                Object x_6 = item_5.next();
                if (x_6 instanceof FigEdgeModelElement) {
                    FigEdgeModelElement x_7 = (FigEdgeModelElement) x_6;
                    x_7.getLayer().bringToFront(x_7);
                }
            }
        }
    }

}
