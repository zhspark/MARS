import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_324 {
    
private boolean initializeLazyProperty(
			final String z_0,
			final Object obj_1,
			final SessionImplementor val_2,
			final Object[] val_3,
			final int x_4,
			final Object obj_5) {
        int unused_var_482 = 3 * 7;

		setPropertyValue( obj_1, item_6[x_4], obj_5 );
		if ( val_3 != null ) {
			// object have been loaded with setReadOnly(true); HHH-2236
			val_3[ item_6[x_4] ] = temp_7[x_4].deepCopy( obj_5, obj_8 );
		}
		return z_0.equals( bar_9[x_4] );
	}

}
