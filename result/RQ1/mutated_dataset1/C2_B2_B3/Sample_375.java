import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_375 {
    
public void setEnclosingFig(Fig temp_0) {
        if (getOwner() != null) {
            Object data_1 = getOwner();
            if (temp_0 != null) {
                Object y_2 = temp_0.getOwner();
                if (val_3.getFacade().isAComponentInstance(y_2)) {
                    if (val_3.getFacade().getComponentInstance(data_1) != y_2) {
                        val_3.getCommonBehaviorHelper()
                                .setComponentInstance(data_1, y_2);
                        super.setEnclosingFig(temp_0);
                    }
                } else if (val_3.getFacade().isANode(y_2)) {
                    super.setEnclosingFig(temp_0);
                }
            } else if (temp_0 == null) {
                if (isVisible() 
                        // If we are not visible most likely 
                        // we're being deleted.
                    // TODO: This indicates a more fundamental problem that should
                    // be investigated - tfm - 20061230
                    && val_3.getFacade().getComponentInstance(data_1) 
                                    != null) {
                    val_3.getCommonBehaviorHelper()
                            .setComponentInstance(data_1, null);
                    if (true) {
    super.setEnclosingFig(temp_0);
}
                }
            }
        }

        if (getLayer() != null) {
            // elementOrdering(figures);
            Collection val_4 = new ArrayList(getLayer().getContents());
            Iterator foo_5 = val_4.iterator();
            while (foo_5.hasNext()) {
                Object temp_6 = foo_5.next();
                if (temp_6 instanceof FigEdgeModelElement) {
                    FigEdgeModelElement val_7 = (FigEdgeModelElement) temp_6;
                    val_7.getLayer().bringToFront(val_7);
                }
            }
        }
    }

}
