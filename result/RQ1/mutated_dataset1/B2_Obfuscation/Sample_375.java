import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_375 {
    
public void setEnclosingFig(Fig x_0) {
        if (getOwner() != null) {
            Object bar_1 = getOwner();
            if (x_0 != null) {
                Object x_2 = x_0.getOwner();
                if (temp_3.getFacade().isAComponentInstance(x_2)) {
                    if (temp_3.getFacade().getComponentInstance(bar_1) != x_2) {
                        temp_3.getCommonBehaviorHelper()
                                .setComponentInstance(bar_1, x_2);
                        super.setEnclosingFig(x_0);
                    }
                } else if (temp_3.getFacade().isANode(x_2)) {
                    super.setEnclosingFig(x_0);
                }
            } else if (x_0 == null) {
                if (isVisible() 
                        // If we are not visible most likely 
                        // we're being deleted.
                    // TODO: This indicates a more fundamental problem that should
                    // be investigated - tfm - 20061230
                    && temp_3.getFacade().getComponentInstance(bar_1) 
                                    != null) {
                    temp_3.getCommonBehaviorHelper()
                            .setComponentInstance(bar_1, null);
                    super.setEnclosingFig(x_0);
                }
            }
        }

        if (getLayer() != null) {
            // elementOrdering(figures);
            Collection item_4 = new ArrayList(getLayer().getContents());
            Iterator y_5 = item_4.iterator();
            while (y_5.hasNext()) {
                Object bar_6 = y_5.next();
                if (bar_6 instanceof FigEdgeModelElement) {
                    FigEdgeModelElement z_7 = (FigEdgeModelElement) bar_6;
                    z_7.getLayer().bringToFront(z_7);
                }
            }
        }
    }

}
