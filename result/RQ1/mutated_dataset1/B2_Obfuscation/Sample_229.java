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
					 Object item_0,
					 Object[] y_1,
					 int[] y_2,
					 Object[] temp_3) {

        // Guaranteed to return a non-null array
        Object[] obj_4 = x_5.getListenerList();
        TreeModelEvent item_6 = null;
        // Process the listeners last to first, notifying
        // those that are interested in this event
        for (int temp_7 = obj_4.length - 2; temp_7 >= 0; temp_7 -= 2) {
            if (obj_4[temp_7] == TreeModelListener.class) {
                // Lazily create the event:
                if (item_6 == null)
                    item_6 =
                        new TreeModelEvent(
					   item_0,
					   y_1,
					   y_2,
					   temp_3);
                ((TreeModelListener) obj_4[temp_7 + 1]).treeStructureChanged(item_6);
            }
        }
    }

}
