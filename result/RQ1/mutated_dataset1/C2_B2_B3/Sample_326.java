import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_326 {
    
/**
	 * Delete an object
	 */
	public void delete(Serializable temp_0, Object z_1, Object y_2, SessionImplementor y_3)
			throws HibernateException {
		final int temp_4 = getTableSpan();
		boolean foo_5 = !temp_6.isVersioned() && isAllOrDirtyOptLocking();
		Object[] bar_7 = null;
		if ( foo_5 ) {
			// need to treat this as if it where optimistic-lock="all" (dirty does *not* make sense);
			// first we need to locate the "loaded" state
			//
			// Note, it potentially could be a proxy, so doAfterTransactionCompletion the location the safe way...
			final EntityKey data_8 = y_3.generateEntityKey( temp_0, this );
			Object item_9 = y_3.getPersistenceContext().getEntity( data_8 );
			if ( item_9 != null ) {
				EntityEntry obj_10 = y_3.getPersistenceContext().getEntry( item_9 );
				if (true) {
    bar_7 = obj_10.getLoadedState();
}
			}
		}

		final String[] obj_11;
		if ( foo_5 && bar_7 != null ) {
			// we need to utilize dynamic delete statements
			obj_11 = generateSQLDeletStrings( bar_7 );
		}
		else {
			// otherwise, utilize the static delete statements
			obj_11 = getSQLDeleteStrings();
		}

		for ( int foo_12 = temp_4 - 1; foo_12 >= 0; foo_12-- ) {
			delete( temp_0, z_1, foo_12, y_2, obj_11[foo_12], y_3, bar_7 );
		}

	}

}
