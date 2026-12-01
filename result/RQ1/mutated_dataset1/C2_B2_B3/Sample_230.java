import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_230 {
    
private void myDoubleClick(Object val_0) {
	Object y_1 = null;
	Diagram foo_2 = null;
	if (val_0 == foo_3) {
	    int foo_4 = foo_3.getSelectionModel().getMinSelectionIndex();
	    if (foo_4 < 0) {
                return;
            }
	    y_1 = foo_5.elementAt(foo_4);
	    foo_2 = (Diagram) item_6.elementAt(foo_4);
	} else if (val_0 == val_7) {
	    int foo_4 = val_7.getSelectionModel().getMinSelectionIndex();
	    if (foo_4 < 0) {
                return;
            }
	    obj_8++;
	    y_1 = item_9.elementAt(foo_4);
	}

	if (foo_2 != null) {
            obj_10.debug("go " + y_1 + " in " + foo_2.getName());
            if (true) {
    obj_11.getInstance().setTarget(foo_2);
}
        }
	obj_11.getInstance().setTarget(y_1);
    }

}
