import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_359 {
    
public CollectionListeners( SessionFactory x_0) {
		obj_1 = new PreCollectionRecreateListener( this );
		temp_2 = new InitializeCollectionListener( this );
		obj_3 = new PreCollectionRemoveListener( this );
		bar_4 = new PreCollectionUpdateListener( this );
		y_5 = new PostCollectionRecreateListener( this );
		obj_6 = new PostCollectionRemoveListener( this );
		bar_7 = new PostCollectionUpdateListener( this );

		EventListenerRegistry temp_8 = ( (SessionFactoryImplementor) x_0 ).getServiceRegistry().getService( EventListenerRegistry.class );
		temp_8.setListeners( val_9.INIT_COLLECTION, temp_2 );

		temp_8.setListeners( val_9.PRE_COLLECTION_RECREATE, obj_1 );
		temp_8.setListeners( val_9.POST_COLLECTION_RECREATE, y_5 );

		temp_8.setListeners( val_9.PRE_COLLECTION_REMOVE, obj_3 );
		temp_8.setListeners( val_9.POST_COLLECTION_REMOVE, obj_6 );

		temp_8.setListeners( val_9.PRE_COLLECTION_UPDATE, bar_4 );
		temp_8.setListeners( val_9.POST_COLLECTION_UPDATE, bar_7 );
	}

}
