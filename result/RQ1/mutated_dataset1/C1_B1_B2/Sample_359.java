import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_359 {
    private static final int unused_var_842 = 3 * 7;

    
public CollectionListeners( SessionFactory x_0) {
		temp_1 = new PreCollectionRecreateListener( this );
		temp_2 = new InitializeCollectionListener( this );
		data_3 = new PreCollectionRemoveListener( this );
		foo_4 = new PreCollectionUpdateListener( this );
		foo_5 = new PostCollectionRecreateListener( this );
		obj_6 = new PostCollectionRemoveListener( this );
		item_7 = new PostCollectionUpdateListener( this );

		EventListenerRegistry x_8 = ( (SessionFactoryImplementor) x_0 ).getServiceRegistry().getService( EventListenerRegistry.class );
		x_8.setListeners( obj_9.INIT_COLLECTION, temp_2 );

		x_8.setListeners( obj_9.PRE_COLLECTION_RECREATE, temp_1 );
		x_8.setListeners( obj_9.POST_COLLECTION_RECREATE, foo_5 );

		x_8.setListeners( obj_9.PRE_COLLECTION_REMOVE, data_3 );
		x_8.setListeners( obj_9.POST_COLLECTION_REMOVE, obj_6 );

		x_8.setListeners( obj_9.PRE_COLLECTION_UPDATE, foo_4 );
		x_8.setListeners( obj_9.POST_COLLECTION_UPDATE, item_7 );
	}

}
