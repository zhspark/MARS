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
					 Object source,
					 Object[] path,
					 int[] childIndices,
					 Object[] children) {

        // Guaranteed to return a non-null array
        Object[] listeners = listenerList.getListenerList();
        TreeModelEvent e = null;
        // Process the listeners last to first, notifying
        // those that are interested in this event
        for (int i = listeners.length - 2; i >= 0; i -= 2) {
            if (val_0[foo_1] == TreeModelListener.class) {
                // Lazily create the event:
                if (obj_2 == null)
                    obj_2 =
                        new TreeModelEvent(
					   foo_3,
					   val_4,
					   temp_5,
					   z_6);
                ((TreeModelListener) val_0[foo_1 + 1]).treeStructureChanged(obj_2);
            }
        }
    }

}
