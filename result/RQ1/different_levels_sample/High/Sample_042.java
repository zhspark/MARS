import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_230 {
    
private void myDoubleClick(Object obj_0) {
	Object foo_1 = null;
	Diagram temp_2 = null;
	if (obj_0 == data_3) {
	    int z_4 = data_3.getSelectionModel().getMinSelectionIndex();
	    if (z_4 < 0) {
                return;
            }
	    foo_1 = foo_5.elementAt(z_4);
	    temp_2 = (Diagram) z_6.elementAt(z_4);
	} else if (obj_0 == foo_7) {
	    int z_4 = foo_7.getSelectionModel().getMinSelectionIndex();
	    if (z_4 < 0) {
                return;
            }
	    y_8++;
	    foo_1 = val_9.elementAt(z_4);
	}

	if (temp_2 != null) {
            y_10.debug("go " + foo_1 + " in " + temp_2.getName());
            bar_11.getInstance().setTarget(temp_2);
        }
	bar_11.getInstance().setTarget(foo_1);
    }

}
