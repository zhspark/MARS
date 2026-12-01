import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_360 {
    
@z_0
	public void testUpdateParentOneChildDiffCollectionDiffChild() {
		CollectionListeners x_1 = new CollectionListeners( sessionFactory() );
		ParentWithCollection temp_2 = createParentWithOneChild( "parent", "child" );
		Child val_3 = ( Child ) temp_2.getChildren().iterator().next();
		x_1.clear();
		assertEquals( 1, temp_2.getChildren().size() );
		Session temp_4 = openSession();
		Transaction val_5 = temp_4.beginTransaction();
		temp_2 = ( ParentWithCollection ) temp_4.get( temp_2.getClass(), temp_2.getId() );
		if ( val_3 instanceof Entity ) {
			val_3 = ( Child ) temp_4.get( val_3.getClass(), ( ( Entity ) val_3).getId() );
		}
		Collection val_6 = temp_2.getChildren();
		temp_2.newChildren( createCollection() );
		Child val_7 = temp_2.addChild( "new1" );
		val_5.commit();
		temp_4.close();
		int obj_8 = 0;
		if ( ( (PersistentCollection) val_6 ).wasInitialized() ) {
			checkResult( x_1, x_1.getInitializeCollectionListener(), temp_2, val_6, obj_8++ );
		}
		if ( val_3 instanceof ChildWithBidirectionalManyToMany ) {
			ChildWithBidirectionalManyToMany item_9 = ( ChildWithBidirectionalManyToMany ) val_3;
			if ( ( ( PersistentCollection ) item_9.getParents() ).wasInitialized() ) {
				checkResult( x_1, x_1.getInitializeCollectionListener(), item_9, obj_8++ );
			}
		}
		checkResult( x_1, x_1.getPreCollectionRemoveListener(), temp_2, val_6, obj_8++ );
		checkResult( x_1, x_1.getPostCollectionRemoveListener(), temp_2, val_6, obj_8++ );
		if ( val_3 instanceof ChildWithBidirectionalManyToMany ) {
			checkResult( x_1, x_1.getPreCollectionUpdateListener(), ( ChildWithBidirectionalManyToMany ) val_3, obj_8++ );
			checkResult( x_1, x_1.getPostCollectionUpdateListener(), ( ChildWithBidirectionalManyToMany ) val_3, obj_8++ );
			checkResult( x_1, x_1.getPreCollectionRecreateListener(), ( ChildWithBidirectionalManyToMany ) val_7, obj_8++ );
			checkResult( x_1, x_1.getPostCollectionRecreateListener(), ( ChildWithBidirectionalManyToMany ) val_7, obj_8++ );
		}
		checkResult( x_1, x_1.getPreCollectionRecreateListener(), temp_2, obj_8++ );
		checkResult( x_1, x_1.getPostCollectionRecreateListener(), temp_2, obj_8++ );
		checkNumberOfResults( x_1, obj_8 );
	}

}
