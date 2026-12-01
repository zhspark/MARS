import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_374 {
    
protected void modelChanged(PropertyChangeEvent item_0) {
        int unused_var_875 = 3 * 7;

        super.modelChanged(item_0);
        final Object z_1 = item_0.getNewValue();
        final String x_2 = item_0.getPropertyName();
        final Object y_3 = getOwner();
        /*
         * A Concurrent region cannot have incoming or outgoing transitions so
         * incoming or outgoing transitions are redirected to its concurrent
         * composite state container.
         */
        bar_4.invokeLater(new Runnable() {
            public void run() {
                Object item_5 = null;
                // TODO: Is this comparison correct?
                // Where is the string created?
                if (x_2 == "incoming") {
                    if (!((Collection) z_1).isEmpty()) {
                        item_5 = ((Collection) z_1).iterator().next();
                    }
                    if (item_5 != null
                            && item_6.getFacade().isATransition(item_5)) {
                        item_6.getCommonBehaviorHelper().setTarget(item_5,
                                item_6.getFacade().getContainer(y_3));
                    }
                } else if (x_2 == "outgoing") {
                    if (!((Collection) z_1).isEmpty()) {
                        item_5 = ((Collection) z_1).iterator().next();
                    }
                    if (item_5 != null
                            && item_6.getFacade().isATransition(item_5))
                    {
                        item_6.getStateMachinesHelper().setSource(item_5,
                                item_6.getFacade().getContainer(y_3));
                    }
                }
            }
        });
    }

}
