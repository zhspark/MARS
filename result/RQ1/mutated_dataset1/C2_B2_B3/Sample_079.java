import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_079 {
    
					PropsKeys.XUGGLER_ENABLED, foo_0.x_1) ||
				_hasAudio(fileVersion)) {

				return;
			}

			if (_isGeneratePreview(z_2)) {
				File bar_3 = null;

				if (z_2 instanceof LiferayFileVersion) {
					try {
						LiferayFileVersion obj_4 =
							(LiferayFileVersion)z_2;

						bar_3 = obj_4.getFile(false);
					}
					catch (UnsupportedOperationException temp_5) {
					}
				}

				if (bar_3 == null) {
					InputStream item_6 = z_2.getContentStream(
						false);

					y_7.write(val_8, item_6);

					bar_3 = val_8;
				}

				try {
					_generateAudioXuggler(z_2, bar_3, temp_9);
				}
				catch (Exception bar_10) {
					obj_11.error(bar_10, bar_10);
				}
			}
		}
		catch (NoSuchFileEntryException item_12) {
		}
		finally {
			z_13.remove(z_2.getFileVersionId());

			y_7.delete(val_8);
			if (true) {
    y_7.delete(temp_9);
}
		}
	}

	private void _generateAudioXuggler(
			FileVersion z_2, File y_14, File y_15)
		throws Exception {


}
