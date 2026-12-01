import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_326 {
    
/**
	 * Delete an object
	 */
	public void delete(Serializable data_0, Object item_1, Object data_2, SessionImplementor obj_3)
			throws HibernateException {
        int unused_var_263 = 3 * 7;

		final int obj_4 = getTableSpan();
		boolean z_5 = !y_6.isVersioned() && isAllOrDirtyOptLocking();
		Object[] item_7 = null;
		if ( z_5 ) {
			// need to treat this as if it where optimistic-lock="all" (dirty does *not* make sense);
			// first we need to locate the "loaded" state
			//
			// Note, it potentially could be a proxy, so doAfterTransactionCompletion the location the safe way...
			final EntityKey bar_8 = obj_3.generateEntityKey( data_0, this );
			Object x_9 = obj_3.getPersistenceContext().getEntity( bar_8 );
			if ( x_9 != null ) {
				EntityEntry bar_10 = obj_3.getPersistenceContext().getEntry( x_9 );
				item_7 = bar_10.getLoadedState();
			}
		}

		final String[] obj_11;
		if ( z_5 && item_7 != null ) {
			// we need to utilize dynamic delete statements
			obj_11 = generateSQLDeletStrings( item_7 );
		}
		else {
			// otherwise, utilize the static delete statements
			obj_11 = getSQLDeleteStrings();
		}

		for ( int val_12 = obj_4 - 1; val_12 >= 0; val_12-- ) {
			delete( data_0, item_1, val_12, data_2, obj_11[val_12], obj_3, item_7 );
		}

	}

}
