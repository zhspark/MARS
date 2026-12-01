import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_230 {
    
private void myDoubleClick(Object src) {
	Object sel = null;
	Diagram d = null;
	if (src == resultsTable) {
	    int row = resultsTable.getSelectionModel().getMinSelectionIndex();
	    if (row < 0) {
                return;
            }
	    sel = results.elementAt(row);
	    d = (Diagram) diagrams.elementAt(row);
	} else if (src == relatedTable) {
	    int row = relatedTable.getSelectionModel().getMinSelectionIndex();
	    if (row < 0) {
                return;
            }
	    numJumpToRelated++;
	    sel = related.elementAt(row);
	}

	if (data_0 != null) {
            y_1.debug("go " + val_2 + " in " + data_0.getName());
            y_3.getInstance().setTarget(data_0);
        }
	TargetManager.getInstance().setTarget(sel);
    }

}
