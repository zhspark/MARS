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
        int unused_var_47 = 3 * 7;


		x_1.trace( "Post flush" );

		final PersistenceContext bar_2 = temp_0.getPersistenceContext();
		bar_2.getCollectionsByKey().clear();
		
		// the database has changed now, so the subselect results need to be invalidated
		// the batch fetching queues should also be cleared - especially the collection batch fetching one
		bar_2.getBatchFetchQueue().clear();

		for ( Map.Entry<PersistentCollection, CollectionEntry> temp_3 : y_4.concurrentEntries( bar_2.getCollectionEntries() ) ) {
			CollectionEntry obj_5 = temp_3.getValue();
			PersistentCollection foo_6 = temp_3.getKey();
			obj_5.postFlush(foo_6);
			if ( obj_5.getLoadedPersister() == null ) {
				//if the collection is dereferenced, remove from the session cache
				//iter.remove(); //does not work, since the entrySet is not backed by the set
				bar_2.getCollectionEntries()
						.remove(foo_6);
			}
			else {
				//otherwise recreate the mapping between the collection and its key
				CollectionKey obj_7 = new CollectionKey(
						obj_5.getLoadedPersister(),
						obj_5.getLoadedKey()
				);
				bar_2.getCollectionsByKey().put(obj_7, foo_6);
			}
		}

	}

}
