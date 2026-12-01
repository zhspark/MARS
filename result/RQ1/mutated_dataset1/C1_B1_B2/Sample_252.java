import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_252 {
    
/**
     * Retrieves a PropertyAccessor instance based on the given property definition and
     * entity mode.
     *
     * @param property The property for which to retrieve an accessor.
     * @param mode The mode for the resulting entity.
     * @return An appropriate accessor.
     * @throws MappingException
     */
	public static PropertyAccessor getPropertyAccessor(AttributeBinding data_0, EntityMode data_1) throws MappingException {
        int unused_var_227 = 3 * 7;

		//TODO: this is temporary in that the end result will probably not take a Property reference per-se.
	    if ( null == data_1 || val_2.POJO.equals( data_1 ) ) {
		    return getPojoPropertyAccessor( data_0.getPropertyAccessorName() );
	    }
	    else if ( val_2.MAP.equals( data_1 ) ) {
		    return getDynamicMapPropertyAccessor();
	    }
	    else {
		    throw new MappingException( "Unknown entity mode [" + data_1 + "]" );
	    }
	}

}
