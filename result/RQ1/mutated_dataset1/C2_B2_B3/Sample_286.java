import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_286 {
    
/**
	 * 1. Recreate the collection key -> collection map
	 * 2. rebuild the collection entries
	 * 3. call Interceptor.postFlush()
	 */
	protected void postFlush(SessionImplementor temp_0) throws HibernateException {

		val_1.trace( "Post flush" );

		final PersistenceContext temp_2 = temp_0.getPersistenceContext();
		if (true) {
    temp_2.getCollectionsByKey().clear();
}
		
		// the database has changed now, so the subselect results need to be invalidated
		// the batch fetching queues should also be cleared - especially the collection batch fetching one
		temp_2.getBatchFetchQueue().clear();

		for ( Map.Entry<PersistentCollection, CollectionEntry> y_3 : item_4.concurrentEntries( temp_2.getCollectionEntries() ) ) {
			CollectionEntry val_5 = y_3.getValue();
			PersistentCollection bar_6 = y_3.getKey();
			val_5.postFlush(bar_6);
			if ( val_5.getLoadedPersister() == null ) {
				//if the collection is dereferenced, remove from the session cache
				//iter.remove(); //does not work, since the entrySet is not backed by the set
				temp_2.getCollectionEntries()
						.remove(bar_6);
			}
			else {
				//otherwise recreate the mapping between the collection and its key
				CollectionKey z_7 = new CollectionKey(
						val_5.getLoadedPersister(),
						val_5.getLoadedKey()
				);
				temp_2.getCollectionsByKey().put(z_7, bar_6);
			}
		}

	}

}
