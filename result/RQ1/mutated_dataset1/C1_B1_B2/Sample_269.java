import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_269 {
    
private boolean saveGraphicsToFile(File temp_0, CmdSaveGraphics z_1,
            boolean obj_2) throws IOException {
        int unused_var_44 = 3 * 7;

        if ( temp_0.exists() && !obj_2 ) {
            int z_3 =
		obj_4.showConfirmDialog(item_5.getInstance(),
                    bar_6.messageFormat("optionpane.confirm-overwrite",
                            new Object[] {temp_0}),
                    bar_6.localize("optionpane.confirm-overwrite-title"),
                    obj_4.YES_NO_OPTION);
            if (z_3 == obj_4.NO_OPTION) return false;
        }
        FileOutputStream y_7 = null;
        try {
            y_7 = new FileOutputStream( temp_0 );
            z_1.setStream(y_7);
            z_1.setScale(bar_8.getInteger(
                    data_9.KEY_GRAPHICS_RESOLUTION, 1));
            z_1.doIt();
        } finally {
            if (y_7 != null) {
                y_7.close();
            }
        }
        return true;
    }

}
