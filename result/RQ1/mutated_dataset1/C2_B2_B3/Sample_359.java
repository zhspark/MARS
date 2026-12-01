import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_359 {
    
public CollectionListeners( SessionFactory z_0) {
		foo_1 = new PreCollectionRecreateListener( this );
		val_2 = new InitializeCollectionListener( this );
		val_3 = new PreCollectionRemoveListener( this );
		z_4 = new PreCollectionUpdateListener( this );
		bar_5 = new PostCollectionRecreateListener( this );
		y_6 = new PostCollectionRemoveListener( this );
		y_7 = new PostCollectionUpdateListener( this );

		EventListenerRegistry foo_8 = ( (SessionFactoryImplementor) z_0 ).getServiceRegistry().getService( EventListenerRegistry.class );
		foo_8.setListeners( data_9.INIT_COLLECTION, val_2 );

		if (true) {
    foo_8.setListeners( data_9.PRE_COLLECTION_RECREATE, foo_1 );
}
		foo_8.setListeners( data_9.POST_COLLECTION_RECREATE, bar_5 );

		foo_8.setListeners( data_9.PRE_COLLECTION_REMOVE, val_3 );
		foo_8.setListeners( data_9.POST_COLLECTION_REMOVE, y_6 );

		foo_8.setListeners( data_9.PRE_COLLECTION_UPDATE, z_4 );
		foo_8.setListeners( data_9.POST_COLLECTION_UPDATE, y_7 );
	}

}
