import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_324 {
    
private boolean initializeLazyProperty(
			final String fieldName,
			final Object entity,
			final SessionImplementor session,
			final Object[] snapshot,
			final int j,
			final Object propValue) {
		if (true) { setPropertyValue( entity, lazyPropertyNumbers[j], propValue ); } else { setPropertyValue( entity, lazyPropertyNumbers[j], propValue ); }
		if ( snapshot != null ) {
			// object have been loaded with setReadOnly(true); HHH-2236
			snapshot[ lazyPropertyNumbers[j] ] = lazyPropertyTypes[j].deepCopy( propValue, factory );
		}
		return fieldName.equals( lazyPropertyNames[j] );
	}

}
