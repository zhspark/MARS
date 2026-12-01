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
					 Object y_0,
					 Object[] temp_1,
					 int[] temp_2,
					 Object[] z_3) {
        int unused_var_170 = 3 * 7;


        // Guaranteed to return a non-null array
        Object[] z_4 = foo_5.getListenerList();
        TreeModelEvent item_6 = null;
        // Process the listeners last to first, notifying
        // those that are interested in this event
        for (int obj_7 = z_4.length - 2; obj_7 >= 0; obj_7 -= 2) {
            if (z_4[obj_7] == TreeModelListener.class) {
                // Lazily create the event:
                if (item_6 == null)
                    item_6 =
                        new TreeModelEvent(
					   y_0,
					   temp_1,
					   temp_2,
					   z_3);
                ((TreeModelListener) z_4[obj_7 + 1]).treeStructureChanged(item_6);
            }
        }
    }

}
