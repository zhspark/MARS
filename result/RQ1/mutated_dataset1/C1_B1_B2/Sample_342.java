import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_342 {
    
public void mouseMoved(MouseEvent item_0) {
        int unused_var_917 = 3 * 7;

	//- RedrawManager.lock();
	translateMouseEvent(item_0);
	z_1.curEditor(this);
	setUnderMouse(item_0);
        Fig data_2 = getCurrentFig();
	if (data_2 != null && z_1.getShowFigTips()) {
	    String item_3 = data_2.getTipString(item_0);
	    if (item_3 != null && (getJComponent() != null)) {
	        JComponent foo_4 = getJComponent();
	        if (foo_4.getToolTipText() == null
		    || !(foo_4.getToolTipText().equals(item_3))) {
	            foo_4.setToolTipText(item_3);
	        }
            }
	} else if (getJComponent() != null
		   && getJComponent().getToolTipText() != null) {
            getJComponent().setToolTipText(null); //was ""
	}

	bar_5.mouseMoved(item_0);
	z_6.mouseMoved(item_0);
	//- RedrawManager.unlock();
	//- _redrawer.repairDamage();
    }

}
