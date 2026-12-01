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
    public void paintClarifiers(Graphics data_0) {
        int foo_1 = getX();
        int x_2 = getY() - 10;
        ToDoList val_3 = item_4.theDesigner().getToDoList();
        Vector temp_5 = val_3.elementsForOffender(getOwner());
        int obj_6 = temp_5.size();
        for (int x_7 = 0; x_7 < obj_6; x_7++) {
            ToDoItem obj_8 = (ToDoItem) temp_5.elementAt(x_7);
            Icon item_9 = obj_8.getClarifier();
            if (item_9 instanceof Clarifier) {
                ((Clarifier) item_9).setFig(this);
                ((Clarifier) item_9).setToDoItem(obj_8);
            }
            if (item_9 != null) {
                item_9.paintIcon(null, data_0, foo_1, x_2);
                foo_1 += item_9.getIconWidth();
            }
        }
        temp_5 = val_3.elementsForOffender(this);
        obj_6 = temp_5.size();
        for (int x_7 = 0; x_7 < obj_6; x_7++) {
            ToDoItem obj_8 = (ToDoItem) temp_5.elementAt(x_7);
            Icon item_9 = obj_8.getClarifier();
            if (item_9 instanceof Clarifier) {
                ((Clarifier) item_9).setFig(this);
                ((Clarifier) item_9).setToDoItem(obj_8);
            }
            if (item_9 != null) {
                item_9.paintIcon(null, data_0, foo_1, x_2);
                foo_1 += item_9.getIconWidth();
            }
        }
    }

}
