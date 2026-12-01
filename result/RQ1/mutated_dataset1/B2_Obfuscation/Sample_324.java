import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_324 {
    
private boolean initializeLazyProperty(
			final String temp_0,
			final Object foo_1,
			final SessionImplementor val_2,
			final Object[] x_3,
			final int item_4,
			final Object z_5) {
		setPropertyValue( foo_1, temp_6[item_4], z_5 );
		if ( x_3 != null ) {
			// object have been loaded with setReadOnly(true); HHH-2236
			x_3[ temp_6[item_4] ] = val_7[item_4].deepCopy( z_5, x_8 );
		}
		return temp_0.equals( bar_9[item_4] );
	}

}
