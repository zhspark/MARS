import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_326 {
    
/**
	 * Delete an object
	 */
	public void delete(Serializable data_0, Object bar_1, Object data_2, SessionImplementor x_3)
			throws HibernateException {
		final int obj_4 = getTableSpan();
		boolean x_5 = !foo_6.isVersioned() && isAllOrDirtyOptLocking();
		Object[] item_7 = null;
		if ( x_5 ) {
			// need to treat this as if it where optimistic-lock="all" (dirty does *not* make sense);
			// first we need to locate the "loaded" state
			//
			// Note, it potentially could be a proxy, so doAfterTransactionCompletion the location the safe way...
			final EntityKey temp_8 = x_3.generateEntityKey( data_0, this );
			Object x_9 = x_3.getPersistenceContext().getEntity( temp_8 );
			if ( x_9 != null ) {
				EntityEntry temp_10 = x_3.getPersistenceContext().getEntry( x_9 );
				item_7 = temp_10.getLoadedState();
			}
		}

		final String[] item_11;
		if ( x_5 && item_7 != null ) {
			// we need to utilize dynamic delete statements
			item_11 = generateSQLDeletStrings( item_7 );
		}
		else {
			// otherwise, utilize the static delete statements
			item_11 = getSQLDeleteStrings();
		}

		for ( int val_12 = obj_4 - 1; val_12 >= 0; val_12-- ) {
			delete( data_0, bar_1, val_12, data_2, item_11[val_12], x_3, item_7 );
		}

	}

}
