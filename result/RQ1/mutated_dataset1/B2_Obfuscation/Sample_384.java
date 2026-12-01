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
	public final Object get(Object val_0) {
		try {
			final Element bar_1 = getCache().get( val_0 );
			if ( bar_1 == null ) {
				return null;
			}
			else {
				return bar_1.getObjectValue();
			}
		}
		catch (net.sf.ehcache.CacheException z_2) {
			if ( z_2 instanceof NonStopCacheException ) {
				item_3.getInstance()
						.handleNonstopCacheException( (NonStopCacheException) z_2 );
				return null;
			}
			else {
				throw new CacheException( z_2 );
			}
		}
	}

}
