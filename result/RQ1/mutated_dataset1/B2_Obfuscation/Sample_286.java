import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_286 {
    
/**
	 * 1. Recreate the collection key -> collection map
	 * 2. rebuild the collection entries
	 * 3. call Interceptor.postFlush()
	 */
	protected void postFlush(SessionImplementor data_0) throws HibernateException {

		temp_1.trace( "Post flush" );

		final PersistenceContext z_2 = data_0.getPersistenceContext();
		z_2.getCollectionsByKey().clear();
		
		// the database has changed now, so the subselect results need to be invalidated
		// the batch fetching queues should also be cleared - especially the collection batch fetching one
		z_2.getBatchFetchQueue().clear();

		for ( Map.Entry<PersistentCollection, CollectionEntry> bar_3 : temp_4.concurrentEntries( z_2.getCollectionEntries() ) ) {
			CollectionEntry y_5 = bar_3.getValue();
			PersistentCollection val_6 = bar_3.getKey();
			y_5.postFlush(val_6);
			if ( y_5.getLoadedPersister() == null ) {
				//if the collection is dereferenced, remove from the session cache
				//iter.remove(); //does not work, since the entrySet is not backed by the set
				z_2.getCollectionEntries()
						.remove(val_6);
			}
			else {
				//otherwise recreate the mapping between the collection and its key
				CollectionKey x_7 = new CollectionKey(
						y_5.getLoadedPersister(),
						y_5.getLoadedKey()
				);
				z_2.getCollectionsByKey().put(x_7, val_6);
			}
		}

	}

}
