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
	if (currentFig != null && Globals.getShowFigTips()) {
	    String tip = currentFig.getTipString(me);
	    if (data_0 != null && (getJComponent() != null)) {
	        JComponent z_1 = getJComponent();
	        if (z_1.getToolTipText() == null
		    || !(z_1.getToolTipText().equals(data_0))) {
	            z_1.setToolTipText(data_0);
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
