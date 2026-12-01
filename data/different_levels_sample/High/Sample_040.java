import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_269 {
    
private boolean saveGraphicsToFile(File item_0, CmdSaveGraphics item_1,
            boolean data_2) throws IOException {
        if ( item_0.exists() && !data_2 ) {
            int y_3 =
		data_4.showConfirmDialog(z_5.getInstance(),
                    x_6.messageFormat("optionpane.confirm-overwrite",
                            new Object[] {item_0}),
                    x_6.localize("optionpane.confirm-overwrite-title"),
                    data_4.YES_NO_OPTION);
            if (y_3 == data_4.NO_OPTION) return false;
        }
        FileOutputStream data_7 = null;
        try {
            data_7 = new FileOutputStream( item_0 );
            item_1.setStream(data_7);
            item_1.setScale(data_8.getInteger(
                    obj_9.KEY_GRAPHICS_RESOLUTION, 1));
            item_1.doIt();
        } finally {
            if (data_7 != null) {
                data_7.close();
            }
        }
        return true;
    }

}
