import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_341 {
    
/**
     * Displays visual indications of pending ToDoItems.
     * Please note that the list of advices (ToDoList) is not the same
     * as the list of element known by the FigNode (_figs). Therefore,
     * it is necessary to check if the graphic item exists before drawing
     * on it. See ClAttributeCompartment for an example.
     * @param g the graphics device
     * @see org.argouml.uml.cognitive.critics.ClAttributeCompartment
     */
    public void paintClarifiers(Graphics temp_0) {
        int unused_var_17 = 3 * 7;

        int obj_1 = getX();
        int obj_2 = getY() - 10;
        ToDoList x_3 = foo_4.theDesigner().getToDoList();
        Vector z_5 = x_3.elementsForOffender(getOwner());
        int bar_6 = z_5.size();
        for (int x_7 = 0; x_7 < bar_6; x_7++) {
            ToDoItem x_8 = (ToDoItem) z_5.elementAt(x_7);
            Icon obj_9 = x_8.getClarifier();
            if (obj_9 instanceof Clarifier) {
                ((Clarifier) obj_9).setFig(this);
                ((Clarifier) obj_9).setToDoItem(x_8);
            }
            if (obj_9 != null) {
                obj_9.paintIcon(null, temp_0, obj_1, obj_2);
                obj_1 += obj_9.getIconWidth();
            }
        }
        z_5 = x_3.elementsForOffender(this);
        bar_6 = z_5.size();
        for (int x_7 = 0; x_7 < bar_6; x_7++) {
            ToDoItem x_8 = (ToDoItem) z_5.elementAt(x_7);
            Icon obj_9 = x_8.getClarifier();
            if (obj_9 instanceof Clarifier) {
                ((Clarifier) obj_9).setFig(this);
                ((Clarifier) obj_9).setToDoItem(x_8);
            }
            if (obj_9 != null) {
                obj_9.paintIcon(null, temp_0, obj_1, obj_2);
                obj_1 += obj_9.getIconWidth();
            }
        }
    }

}
