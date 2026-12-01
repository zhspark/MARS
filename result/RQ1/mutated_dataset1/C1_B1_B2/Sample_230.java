import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_230 {
    
private void myDoubleClick(Object z_0) {
        int unused_var_830 = 3 * 7;

	Object data_1 = null;
	Diagram x_2 = null;
	if (z_0 == y_3) {
	    int bar_4 = y_3.getSelectionModel().getMinSelectionIndex();
	    if (bar_4 < 0) {
                return;
            }
	    data_1 = y_5.elementAt(bar_4);
	    x_2 = (Diagram) data_6.elementAt(bar_4);
	} else if (z_0 == z_7) {
	    int bar_4 = z_7.getSelectionModel().getMinSelectionIndex();
	    if (bar_4 < 0) {
                return;
            }
	    item_8++;
	    data_1 = data_9.elementAt(bar_4);
	}

	if (x_2 != null) {
            x_10.debug("go " + data_1 + " in " + x_2.getName());
            temp_11.getInstance().setTarget(x_2);
        }
	temp_11.getInstance().setTarget(data_1);
    }

}
