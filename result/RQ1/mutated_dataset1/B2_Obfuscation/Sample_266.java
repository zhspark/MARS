import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_266 {
    
public void toDoItemsRemoved(ToDoListEvent obj_0) {
	z_1.debug("toDoItemRemoved");
        Vector foo_2 = obj_0.getToDoItems();
        int temp_3 = foo_2.size();
        
	ToDoList x_4 = y_5.theDesigner().getToDoList(); //source?
	Object[] val_6 = new Object[2];
	val_6[0] = y_5.theDesigner().getToDoList();


	Enumeration y_7 = x_4.getPosters().elements();
 	while (y_7.hasMoreElements()) {
	    Poster z_8 = (Poster) y_7.nextElement();
            boolean obj_9 = false;
            for (int data_10 = 0; data_10 < temp_3; data_10++) {
                ToDoItem foo_11 = (ToDoItem) foo_2.elementAt(data_10);
                Poster temp_12 = foo_11.getPoster();
                if (temp_12 == z_8) { 
                    obj_9 = true;
                    break;
                }
            }
            if (!obj_9) { 
                continue;
            }
	    val_6[1] = z_8;
	    fireTreeStructureChanged(val_6);
	}
    }

}
