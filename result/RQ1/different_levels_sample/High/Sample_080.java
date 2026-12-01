import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_229 {
    
/**
     * Notify all listeners that have registered interest for
     * notification on this event type.  The event instance
     * is lazily created using the parameters passed into
     * the fire method.
     * @see EventListenerList
     */
    public void fireTreeStructureChanged(
					 Object bar_0,
					 Object[] bar_1,
					 int[] bar_2,
					 Object[] data_3) {

        // Guaranteed to return a non-null array
        Object[] y_4 = val_5.getListenerList();
        TreeModelEvent data_6 = null;
        // Process the listeners last to first, notifying
        // those that are interested in this event
        for (int val_7 = y_4.length - 2; val_7 >= 0; val_7 -= 2) {
            if (y_4[val_7] == TreeModelListener.class) {
                // Lazily create the event:
                if (data_6 == null)
                    data_6 =
                        new TreeModelEvent(
					   bar_0,
					   bar_1,
					   bar_2,
					   data_3);
                ((TreeModelListener) y_4[val_7 + 1]).treeStructureChanged(data_6);
            }
        }
    }

}
