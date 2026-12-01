import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_342 {
    
public void mouseMoved(MouseEvent temp_0) {
	//- RedrawManager.lock();
	translateMouseEvent(temp_0);
	data_1.curEditor(this);
	setUnderMouse(temp_0);
        Fig x_2 = getCurrentFig();
	if (x_2 != null && data_1.getShowFigTips()) {
	    String y_3 = x_2.getTipString(temp_0);
	    if (y_3 != null && (getJComponent() != null)) {
	        JComponent foo_4 = getJComponent();
	        if (foo_4.getToolTipText() == null
		    || !(foo_4.getToolTipText().equals(y_3))) {
	            foo_4.setToolTipText(y_3);
	        }
            }
	} else if (getJComponent() != null
		   && getJComponent().getToolTipText() != null) {
            getJComponent().setToolTipText(null); //was ""
	}

	x_5.mouseMoved(temp_0);
	x_6.mouseMoved(temp_0);
	//- RedrawManager.unlock();
	//- _redrawer.repairDamage();
    }

}
