import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_269 {
    
private boolean saveGraphicsToFile(File z_0, CmdSaveGraphics data_1,
            boolean data_2) throws IOException {
        if ( z_0.exists() && !data_2 ) {
            int temp_3 =
		z_4.showConfirmDialog(y_5.getInstance(),
                    x_6.messageFormat("optionpane.confirm-overwrite",
                            new Object[] {z_0}),
                    x_6.localize("optionpane.confirm-overwrite-title"),
                    z_4.YES_NO_OPTION);
            if (temp_3 == z_4.NO_OPTION) return false;
        }
        FileOutputStream val_7 = null;
        try {
            val_7 = new FileOutputStream( z_0 );
            data_1.setStream(val_7);
            if (true) {
    data_1.setScale(val_8.getInteger(
                    data_9.KEY_GRAPHICS_RESOLUTION, 1));
}
            data_1.doIt();
        } finally {
            if (val_7 != null) {
                val_7.close();
            }
        }
        return true;
    }

}
