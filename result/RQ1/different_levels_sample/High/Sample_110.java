import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_266 {
    
public void toDoItemsRemoved(ToDoListEvent data_0) {
	obj_1.debug("toDoItemRemoved");
        Vector temp_2 = data_0.getToDoItems();
        int val_3 = temp_2.size();
        
	ToDoList bar_4 = data_5.theDesigner().getToDoList(); //source?
	Object[] val_6 = new Object[2];
	val_6[0] = data_5.theDesigner().getToDoList();


	Enumeration foo_7 = bar_4.getPosters().elements();
 	while (foo_7.hasMoreElements()) {
	    Poster y_8 = (Poster) foo_7.nextElement();
            boolean z_9 = false;
            for (int z_10 = 0; z_10 < val_3; z_10++) {
                ToDoItem z_11 = (ToDoItem) temp_2.elementAt(z_10);
                Poster y_12 = z_11.getPoster();
                if (y_12 == y_8) { 
                    z_9 = true;
                    break;
                }
            }
            if (!z_9) { 
                continue;
            }
	    val_6[1] = y_8;
	    fireTreeStructureChanged(val_6);
	}
    }

}
