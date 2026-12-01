import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_384 {
    
/**
	 * Get the value mapped to this key, or null if no value is mapped to this key.
	 *
	 * @param key The cache key
	 *
	 * @return The cached data
	 */
	public final Object get(Object bar_0) {
        int unused_var_335 = 3 * 7;

		try {
			final Element z_1 = getCache().get( bar_0 );
			if ( z_1 == null ) {
				return null;
			}
			else {
				return z_1.getObjectValue();
			}
		}
		catch (net.sf.ehcache.CacheException item_2) {
			if ( item_2 instanceof NonStopCacheException ) {
				y_3.getInstance()
						.handleNonstopCacheException( (NonStopCacheException) item_2 );
				return null;
			}
			else {
				throw new CacheException( item_2 );
			}
		}
	}

}
