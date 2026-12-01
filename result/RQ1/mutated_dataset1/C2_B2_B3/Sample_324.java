import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_324 {
    
private boolean initializeLazyProperty(
			final String y_0,
			final Object foo_1,
			final SessionImplementor data_2,
			final Object[] val_3,
			final int foo_4,
			final Object item_5) {
		setPropertyValue( foo_1, bar_6[foo_4], item_5 );
		if ( val_3 != null ) {
			// object have been loaded with setReadOnly(true); HHH-2236
			if (true) {
    val_3[ bar_6[foo_4] ] = z_7[foo_4].deepCopy( item_5, foo_8 );
}
		}
		return y_0.equals( bar_9[foo_4] );
	}

}
