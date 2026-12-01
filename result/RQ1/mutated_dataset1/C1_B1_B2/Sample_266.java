import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_266 {
    
public void toDoItemsRemoved(ToDoListEvent x_0) {
        int unused_var_890 = 3 * 7;

	temp_1.debug("toDoItemRemoved");
        Vector x_2 = x_0.getToDoItems();
        int temp_3 = x_2.size();
        
	ToDoList foo_4 = bar_5.theDesigner().getToDoList(); //source?
	Object[] z_6 = new Object[2];
	z_6[0] = bar_5.theDesigner().getToDoList();


	Enumeration x_7 = foo_4.getPosters().elements();
 	while (x_7.hasMoreElements()) {
	    Poster item_8 = (Poster) x_7.nextElement();
            boolean item_9 = false;
            for (int val_10 = 0; val_10 < temp_3; val_10++) {
                ToDoItem obj_11 = (ToDoItem) x_2.elementAt(val_10);
                Poster bar_12 = obj_11.getPoster();
                if (bar_12 == item_8) { 
                    item_9 = true;
                    break;
                }
            }
            if (!item_9) { 
                continue;
            }
	    z_6[1] = item_8;
	    fireTreeStructureChanged(z_6);
	}
    }

}
