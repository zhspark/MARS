import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_269 {
    
private boolean saveGraphicsToFile(File y_0, CmdSaveGraphics temp_1,
            boolean x_2) throws IOException {
        if ( y_0.exists() && !x_2 ) {
            int y_3 =
		obj_4.showConfirmDialog(item_5.getInstance(),
                    foo_6.messageFormat("optionpane.confirm-overwrite",
                            new Object[] {y_0}),
                    foo_6.localize("optionpane.confirm-overwrite-title"),
                    obj_4.YES_NO_OPTION);
            if (y_3 == obj_4.NO_OPTION) return false;
        }
        FileOutputStream item_7 = null;
        try {
            item_7 = new FileOutputStream( y_0 );
            temp_1.setStream(item_7);
            temp_1.setScale(foo_8.getInteger(
                    z_9.KEY_GRAPHICS_RESOLUTION, 1));
            temp_1.doIt();
        } finally {
            if (item_7 != null) {
                item_7.close();
            }
        }
        return true;
    }

}
