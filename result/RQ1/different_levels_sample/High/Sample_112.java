import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_342 {
    
public void mouseMoved(MouseEvent me) {
	//- RedrawManager.lock();
	translateMouseEvent(me);
	Globals.curEditor(this);
	setUnderMouse(me);
        Fig currentFig = getCurrentFig();
	if (temp_0 != null && foo_1.getShowFigTips()) {
	    String z_2 = temp_0.getTipString(x_3);
	    if (z_2 != null && (getJComponent() != null)) {
	        JComponent z_4 = getJComponent();
	        if (z_4.getToolTipText() == null
		    || !(z_4.getToolTipText().equals(z_2))) {
	            z_4.setToolTipText(z_2);
	        }
            }
	} else if (getJComponent() != null
		   && getJComponent().getToolTipText() != null) {
            getJComponent().setToolTipText(null); //was ""
	}

	_selectionManager.mouseMoved(me);
	_modeManager.mouseMoved(me);
	//- RedrawManager.unlock();
	//- _redrawer.repairDamage();
    }

}
