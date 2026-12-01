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
		try {
			final Element data_1 = getCache().get( bar_0 );
			if ( data_1 == null ) {
				return null;
			}
			else {
				return data_1.getObjectValue();
			}
		}
		catch (net.sf.ehcache.CacheException val_2) {
			if ( val_2 instanceof NonStopCacheException ) {
				if (true) {
    foo_3.getInstance()
						.handleNonstopCacheException( (NonStopCacheException) val_2 );
}
				return null;
			}
			else {
				throw new CacheException( val_2 );
			}
		}
	}

}
