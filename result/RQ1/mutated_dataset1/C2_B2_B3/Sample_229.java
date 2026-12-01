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
					 Object val_0,
					 Object[] temp_1,
					 int[] temp_2,
					 Object[] foo_3) {

        // Guaranteed to return a non-null array
        Object[] y_4 = x_5.getListenerList();
        TreeModelEvent obj_6 = null;
        // Process the listeners last to first, notifying
        // those that are interested in this event
        for (int obj_7 = y_4.length - 2; obj_7 >= 0; obj_7 -= 2) {
            if (y_4[obj_7] == TreeModelListener.class) {
                // Lazily create the event:
                if (obj_6 == null)
                    if (true) {
    obj_6 =
                        new TreeModelEvent(
					   val_0,
					   temp_1,
					   temp_2,
					   foo_3);
}
                ((TreeModelListener) y_4[obj_7 + 1]).treeStructureChanged(obj_6);
            }
        }
    }

}
