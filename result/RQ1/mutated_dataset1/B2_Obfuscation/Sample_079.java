import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_079 {
    
					PropsKeys.XUGGLER_ENABLED, bar_0.z_1) ||
				_hasAudio(fileVersion)) {

				return;
			}

			if (_isGeneratePreview(y_2)) {
				File y_3 = null;

				if (y_2 instanceof LiferayFileVersion) {
					try {
						LiferayFileVersion foo_4 =
							(LiferayFileVersion)y_2;

						y_3 = foo_4.getFile(false);
					}
					catch (UnsupportedOperationException data_5) {
					}
				}

				if (y_3 == null) {
					InputStream x_6 = y_2.getContentStream(
						false);

					data_7.write(z_8, x_6);

					y_3 = z_8;
				}

				try {
					_generateAudioXuggler(y_2, y_3, y_9);
				}
				catch (Exception val_10) {
					x_11.error(val_10, val_10);
				}
			}
		}
		catch (NoSuchFileEntryException z_12) {
		}
		finally {
			item_13.remove(y_2.getFileVersionId());

			data_7.delete(z_8);
			data_7.delete(y_9);
		}
	}

	private void _generateAudioXuggler(
			FileVersion y_2, File x_14, File foo_15)
		throws Exception {


}
