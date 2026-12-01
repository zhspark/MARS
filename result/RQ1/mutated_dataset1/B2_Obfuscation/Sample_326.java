import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_326 {
    
/**
	 * Delete an object
	 */
	public void delete(Serializable item_0, Object temp_1, Object item_2, SessionImplementor item_3)
			throws HibernateException {
		final int x_4 = getTableSpan();
		boolean val_5 = !item_6.isVersioned() && isAllOrDirtyOptLocking();
		Object[] bar_7 = null;
		if ( val_5 ) {
			// need to treat this as if it where optimistic-lock="all" (dirty does *not* make sense);
			// first we need to locate the "loaded" state
			//
			// Note, it potentially could be a proxy, so doAfterTransactionCompletion the location the safe way...
			final EntityKey foo_8 = item_3.generateEntityKey( item_0, this );
			Object val_9 = item_3.getPersistenceContext().getEntity( foo_8 );
			if ( val_9 != null ) {
				EntityEntry obj_10 = item_3.getPersistenceContext().getEntry( val_9 );
				bar_7 = obj_10.getLoadedState();
			}
		}

		final String[] x_11;
		if ( val_5 && bar_7 != null ) {
			// we need to utilize dynamic delete statements
			x_11 = generateSQLDeletStrings( bar_7 );
		}
		else {
			// otherwise, utilize the static delete statements
			x_11 = getSQLDeleteStrings();
		}

		for ( int foo_12 = x_4 - 1; foo_12 >= 0; foo_12-- ) {
			delete( item_0, temp_1, foo_12, item_2, x_11[foo_12], item_3, bar_7 );
		}

	}

}
