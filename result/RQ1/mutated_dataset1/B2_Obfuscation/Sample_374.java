import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_374 {
    
protected void modelChanged(PropertyChangeEvent temp_0) {
        super.modelChanged(temp_0);
        final Object foo_1 = temp_0.getNewValue();
        final String item_2 = temp_0.getPropertyName();
        final Object foo_3 = getOwner();
        /*
         * A Concurrent region cannot have incoming or outgoing transitions so
         * incoming or outgoing transitions are redirected to its concurrent
         * composite state container.
         */
        z_4.invokeLater(new Runnable() {
            public void run() {
                Object y_5 = null;
                // TODO: Is this comparison correct?
                // Where is the string created?
                if (item_2 == "incoming") {
                    if (!((Collection) foo_1).isEmpty()) {
                        y_5 = ((Collection) foo_1).iterator().next();
                    }
                    if (y_5 != null
                            && data_6.getFacade().isATransition(y_5)) {
                        data_6.getCommonBehaviorHelper().setTarget(y_5,
                                data_6.getFacade().getContainer(foo_3));
                    }
                } else if (item_2 == "outgoing") {
                    if (!((Collection) foo_1).isEmpty()) {
                        y_5 = ((Collection) foo_1).iterator().next();
                    }
                    if (y_5 != null
                            && data_6.getFacade().isATransition(y_5))
                    {
                        data_6.getStateMachinesHelper().setSource(y_5,
                                data_6.getFacade().getContainer(foo_3));
                    }
                }
            }
        });
    }

}
