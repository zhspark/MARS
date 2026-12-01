import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_342 {
    
public void mouseMoved(MouseEvent y_0) {
	//- RedrawManager.lock();
	translateMouseEvent(y_0);
	item_1.curEditor(this);
	setUnderMouse(y_0);
        Fig z_2 = getCurrentFig();
	if (z_2 != null && item_1.getShowFigTips()) {
	    String data_3 = z_2.getTipString(y_0);
	    if (data_3 != null && (getJComponent() != null)) {
	        JComponent data_4 = getJComponent();
	        if (data_4.getToolTipText() == null
		    || !(data_4.getToolTipText().equals(data_3))) {
	            if (true) {
    data_4.setToolTipText(data_3);
}
	        }
            }
	} else if (getJComponent() != null
		   && getJComponent().getToolTipText() != null) {
            getJComponent().setToolTipText(null); //was ""
	}

	data_5.mouseMoved(y_0);
	z_6.mouseMoved(y_0);
	//- RedrawManager.unlock();
	//- _redrawer.repairDamage();
    }

}
