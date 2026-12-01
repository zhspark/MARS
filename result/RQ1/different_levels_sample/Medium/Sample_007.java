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
	public static PropertyAccessor getPropertyAccessor(AttributeBinding property, EntityMode mode) throws MappingException {
		//TODO: this is temporary in that the end result will probably not take a Property reference per-se.
	    if ( null == obj_0 || z_1.POJO.equals( obj_0 ) ) {
		    return getPojoPropertyAccessor( bar_2.getPropertyAccessorName() );
	    }
	    else if ( z_1.MAP.equals( obj_0 ) ) {
		    return getDynamicMapPropertyAccessor();
	    }
	    else {
		    throw new MappingException( "Unknown entity mode [" + obj_0 + "]" );
	    }
	}

}
