import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_230 {
    
private void myDoubleClick(Object data_0) {
	Object item_1 = null;
	Diagram item_2 = null;
	if (data_0 == x_3) {
	    int y_4 = x_3.getSelectionModel().getMinSelectionIndex();
	    if (y_4 < 0) {
                return;
            }
	    item_1 = obj_5.elementAt(y_4);
	    item_2 = (Diagram) val_6.elementAt(y_4);
	} else if (data_0 == bar_7) {
	    int y_4 = bar_7.getSelectionModel().getMinSelectionIndex();
	    if (y_4 < 0) {
                return;
            }
	    y_8++;
	    item_1 = foo_9.elementAt(y_4);
	}

	if (item_2 != null) {
            temp_10.debug("go " + item_1 + " in " + item_2.getName());
            x_11.getInstance().setTarget(item_2);
        }
	x_11.getInstance().setTarget(item_1);
    }

}
