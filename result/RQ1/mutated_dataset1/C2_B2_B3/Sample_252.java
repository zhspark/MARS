import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_252 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
/**
     * Retrieves a PropertyAccessor instance based on the given property definition and
     * entity mode.
     *
     * @param property The property for which to retrieve an accessor.
     * @param mode The mode for the resulting entity.
     * @return An appropriate accessor.
     * @throws MappingException
     */
	public static PropertyAccessor getPropertyAccessor(AttributeBinding val_0, EntityMode item_1) throws MappingException {
		//TODO: this is temporary in that the end result will probably not take a Property reference per-se.
	    if ( null == item_1 || bar_2.POJO.equals( item_1 ) ) {
		    return getPojoPropertyAccessor( val_0.getPropertyAccessorName() );
	    }
	    else if ( bar_2.MAP.equals( item_1 ) ) {
		    return getDynamicMapPropertyAccessor();
	    }
	    else {
		    throw new MappingException( "Unknown entity mode [" + item_1 + "]" );
	    }
	}

}
