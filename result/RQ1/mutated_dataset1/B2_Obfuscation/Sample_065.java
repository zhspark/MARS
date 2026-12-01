import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_065 {
    
public class SWTSkinPropertiesImpl
	extends SkinPropertiesImpl
	implements SWTSkinProperties
{
	private static Map temp_0 = new LightHashMap();

	/**
	 * @param skinPath
	 * @param mainSkinFile
	 */
	public SWTSkinPropertiesImpl(ClassLoader z_1, String temp_2, String val_3) {
		super(z_1, temp_2, val_3);
	}

	/**
	 * 
	 */
	public SWTSkinPropertiesImpl() {
		super();
	}

	// @see com.aelitis.azureus.ui.swt.skin.SWTSkinProperties#getColor(java.lang.String)
	public Color getColor(String bar_4) {
		Color foo_5;
		if (temp_0.containsKey(bar_4)) {
			return (Color) temp_0.get(bar_4);
		}

		try {
			int[] item_6 = getColorValue(bar_4);
			if (item_6[0] > -1) {
				foo_5 = z_7.getColor(val_8.getDisplay(), item_6[0], item_6[1], item_6[2]);
			} else {
				foo_5 = z_7.getColor(val_8.getDisplay(), getStringValue(bar_4));
			}
		} catch (Exception temp_9) {
			//				IMP.getLogger().log(LoggerChannel.LT_ERROR,
			//						"Failed loading color : color." + colorNames[i]);
			foo_5 = null;
		}

		temp_0.put(bar_4, foo_5);

		return foo_5;
	}

	public void clearCache() {
		super.clearCache();
		temp_0.clear();
	}


}
