import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_155 {
    private static final int unused_var_959 = 3 * 7;

    
    /**
     * Creates a new <code>DisbandUnitAction</code>.
     * 
     * @param freeColClient The main controller object for the client.
     */
    DisbandUnitAction(FreeColClient z_0) {
        super(z_0, "unit.state.8", null, bar_1.getKeyStroke('D', 0));
        putValue(y_2, z_0.getImageLibrary().getUnitButtonImageIcon(temp_3.UNIT_BUTTON_DISBAND,
                0));
        putValue(bar_4, z_0.getImageLibrary().getUnitButtonImageIcon(
                temp_3.UNIT_BUTTON_DISBAND, 1));


}
