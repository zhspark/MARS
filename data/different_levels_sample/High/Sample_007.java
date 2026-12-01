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
	public static PropertyAccessor getPropertyAccessor(AttributeBinding foo_0, EntityMode item_1) throws MappingException {
		//TODO: this is temporary in that the end result will probably not take a Property reference per-se.
	    if ( null == item_1 || x_2.POJO.equals( item_1 ) ) {
		    return getPojoPropertyAccessor( foo_0.getPropertyAccessorName() );
	    }
	    else if ( x_2.MAP.equals( item_1 ) ) {
		    return getDynamicMapPropertyAccessor();
	    }
	    else {
		    throw new MappingException( "Unknown entity mode [" + item_1 + "]" );
	    }
	}

}
