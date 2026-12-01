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
	public static PropertyAccessor getPropertyAccessor(AttributeBinding foo_0, EntityMode temp_1) throws MappingException {
		//TODO: this is temporary in that the end result will probably not take a Property reference per-se.
	    if ( null == temp_1 || item_2.POJO.equals( temp_1 ) ) {
		    return getPojoPropertyAccessor( foo_0.getPropertyAccessorName() );
	    }
	    else if ( item_2.MAP.equals( temp_1 ) ) {
		    return getDynamicMapPropertyAccessor();
	    }
	    else {
		    throw new MappingException( "Unknown entity mode [" + temp_1 + "]" );
	    }
	}

}
