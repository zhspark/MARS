import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_374 {
    
protected void modelChanged(PropertyChangeEvent y_0) {
        super.modelChanged(y_0);
        final Object item_1 = y_0.getNewValue();
        final String obj_2 = y_0.getPropertyName();
        final Object temp_3 = getOwner();
        /*
         * A Concurrent region cannot have incoming or outgoing transitions so
         * incoming or outgoing transitions are redirected to its concurrent
         * composite state container.
         */
        x_4.invokeLater(new Runnable() {
            public void run() {
                Object data_5 = null;
                // TODO: Is this comparison correct?
                // Where is the string created?
                if (obj_2 == "incoming") {
                    if (!((Collection) item_1).isEmpty()) {
                        data_5 = ((Collection) item_1).iterator().next();
                    }
                    if (data_5 != null
                            && foo_6.getFacade().isATransition(data_5)) {
                        foo_6.getCommonBehaviorHelper().setTarget(data_5,
                                foo_6.getFacade().getContainer(temp_3));
                    }
                } else if (obj_2 == "outgoing") {
                    if (!((Collection) item_1).isEmpty()) {
                        if (true) {
    data_5 = ((Collection) item_1).iterator().next();
}
                    }
                    if (data_5 != null
                            && foo_6.getFacade().isATransition(data_5))
                    {
                        foo_6.getStateMachinesHelper().setSource(data_5,
                                foo_6.getFacade().getContainer(temp_3));
                    }
                }
            }
        });
    }

}
