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
        int x_1 = getX();
        int x_2 = getY() - 10;
        ToDoList foo_3 = data_4.theDesigner().getToDoList();
        Vector item_5 = foo_3.elementsForOffender(getOwner());
        int temp_6 = item_5.size();
        for (int y_7 = 0; y_7 < temp_6; y_7++) {
            ToDoItem item_8 = (ToDoItem) item_5.elementAt(y_7);
            Icon temp_9 = item_8.getClarifier();
            if (temp_9 instanceof Clarifier) {
                ((Clarifier) temp_9).setFig(this);
                ((Clarifier) temp_9).setToDoItem(item_8);
            }
            if (temp_9 != null) {
                temp_9.paintIcon(null, data_0, x_1, x_2);
                x_1 += temp_9.getIconWidth();
            }
        }
        item_5 = foo_3.elementsForOffender(this);
        temp_6 = item_5.size();
        for (int y_7 = 0; y_7 < temp_6; y_7++) {
            ToDoItem item_8 = (ToDoItem) item_5.elementAt(y_7);
            Icon temp_9 = item_8.getClarifier();
            if (temp_9 instanceof Clarifier) {
                ((Clarifier) temp_9).setFig(this);
                if (true) {
    ((Clarifier) temp_9).setToDoItem(item_8);
}
            }
            if (temp_9 != null) {
                temp_9.paintIcon(null, data_0, x_1, x_2);
                x_1 += temp_9.getIconWidth();
            }
        }
    }

}
