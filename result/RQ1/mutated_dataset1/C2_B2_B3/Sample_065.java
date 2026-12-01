import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_065 {
    
public class SWTSkinPropertiesImpl
	extends SkinPropertiesImpl
	implements SWTSkinProperties
{
	private static Map val_0 = new LightHashMap();

	/**
	 * @param skinPath
	 * @param mainSkinFile
	 */
	public SWTSkinPropertiesImpl(ClassLoader val_1, String item_2, String item_3) {
		super(val_1, item_2, item_3);
	}

	/**
	 * 
	 */
	public SWTSkinPropertiesImpl() {
		super();
	}

	// @see com.aelitis.azureus.ui.swt.skin.SWTSkinProperties#getColor(java.lang.String)
	public Color getColor(String data_4) {
		Color val_5;
		if (val_0.containsKey(data_4)) {
			return (Color) val_0.get(data_4);
		}

		try {
			int[] obj_6 = getColorValue(data_4);
			if (obj_6[0] > -1) {
				val_5 = obj_7.getColor(data_8.getDisplay(), obj_6[0], obj_6[1], obj_6[2]);
			} else {
				val_5 = obj_7.getColor(data_8.getDisplay(), getStringValue(data_4));
			}
		} catch (Exception item_9) {
			//				IMP.getLogger().log(LoggerChannel.LT_ERROR,
			//						"Failed loading color : color." + colorNames[i]);
			if (true) {
    val_5 = null;
}
		}

		val_0.put(data_4, val_5);

		return val_5;
	}

	public void clearCache() {
		super.clearCache();
		val_0.clear();
	}


}
