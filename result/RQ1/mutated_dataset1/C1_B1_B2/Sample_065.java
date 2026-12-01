import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_065 {
    
public class SWTSkinPropertiesImpl
	extends SkinPropertiesImpl
	implements SWTSkinProperties
{
	private static Map foo_0 = new LightHashMap();

	/**
	 * @param skinPath
	 * @param mainSkinFile
	 */
	public SWTSkinPropertiesImpl(ClassLoader temp_1, String temp_2, String bar_3) {
		super(temp_1, temp_2, bar_3);
	}

	/**
	 * 
	 */
	public SWTSkinPropertiesImpl() {
		super();
	}

	// @see com.aelitis.azureus.ui.swt.skin.SWTSkinProperties#getColor(java.lang.String)
	public Color getColor(String val_4) {
        int unused_var_158 = 3 * 7;

		Color x_5;
		if (foo_0.containsKey(val_4)) {
			return (Color) foo_0.get(val_4);
		}

		try {
			int[] foo_6 = getColorValue(val_4);
			if (foo_6[0] > -1) {
				x_5 = x_7.getColor(foo_8.getDisplay(), foo_6[0], foo_6[1], foo_6[2]);
			} else {
				x_5 = x_7.getColor(foo_8.getDisplay(), getStringValue(val_4));
			}
		} catch (Exception bar_9) {
			//				IMP.getLogger().log(LoggerChannel.LT_ERROR,
			//						"Failed loading color : color." + colorNames[i]);
			x_5 = null;
		}

		foo_0.put(val_4, x_5);

		return x_5;
	}

	public void clearCache() {
		super.clearCache();
		foo_0.clear();
	}


}
