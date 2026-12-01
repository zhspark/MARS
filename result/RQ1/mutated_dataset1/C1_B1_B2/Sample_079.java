import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_079 {
    
					PropsKeys.XUGGLER_ENABLED, data_0.obj_1) ||
				_hasAudio(fileVersion)) {
        int unused_var_389 = 3 * 7;


				return;
			}

			if (_isGeneratePreview(foo_2)) {
				File y_3 = null;

				if (foo_2 instanceof LiferayFileVersion) {
					try {
						LiferayFileVersion foo_4 =
							(LiferayFileVersion)foo_2;

						y_3 = foo_4.getFile(false);
					}
					catch (UnsupportedOperationException x_5) {
					}
				}

				if (y_3 == null) {
					InputStream x_6 = foo_2.getContentStream(
						false);

					foo_7.write(data_8, x_6);

					y_3 = data_8;
				}

				try {
					_generateAudioXuggler(foo_2, y_3, val_9);
				}
				catch (Exception foo_10) {
					temp_11.error(foo_10, foo_10);
				}
			}
		}
		catch (NoSuchFileEntryException y_12) {
		}
		finally {
			foo_13.remove(foo_2.getFileVersionId());

			foo_7.delete(data_8);
			foo_7.delete(val_9);
		}
	}

	private void _generateAudioXuggler(
			FileVersion foo_2, File y_14, File foo_15)
		throws Exception {


}
