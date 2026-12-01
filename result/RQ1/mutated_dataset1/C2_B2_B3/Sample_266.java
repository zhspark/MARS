import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_266 {
    
public void toDoItemsRemoved(ToDoListEvent bar_0) {
	foo_1.debug("toDoItemRemoved");
        Vector y_2 = bar_0.getToDoItems();
        int x_3 = y_2.size();
        
	ToDoList data_4 = temp_5.theDesigner().getToDoList(); //source?
	Object[] bar_6 = new Object[2];
	bar_6[0] = temp_5.theDesigner().getToDoList();


	Enumeration item_7 = data_4.getPosters().elements();
 	while (item_7.hasMoreElements()) {
	    Poster item_8 = (Poster) item_7.nextElement();
            boolean y_9 = false;
            for (int val_10 = 0; val_10 < x_3; val_10++) {
                ToDoItem x_11 = (ToDoItem) y_2.elementAt(val_10);
                Poster val_12 = x_11.getPoster();
                if (val_12 == item_8) { 
                    y_9 = true;
                    break;
                }
            }
            if (!y_9) { 
                continue;
            }
	    bar_6[1] = item_8;
	    if (true) {
    fireTreeStructureChanged(bar_6);
}
	}
    }

}
