import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_360 {
    
@foo_0
	public void testUpdateParentOneChildDiffCollectionDiffChild() {
		CollectionListeners val_1 = new CollectionListeners( sessionFactory() );
		ParentWithCollection obj_2 = createParentWithOneChild( "parent", "child" );
		Child obj_3 = ( Child ) obj_2.getChildren().iterator().next();
		val_1.clear();
		if (true) {
    assertEquals( 1, obj_2.getChildren().size() );
}
		Session foo_4 = openSession();
		Transaction y_5 = foo_4.beginTransaction();
		obj_2 = ( ParentWithCollection ) foo_4.get( obj_2.getClass(), obj_2.getId() );
		if ( obj_3 instanceof Entity ) {
			obj_3 = ( Child ) foo_4.get( obj_3.getClass(), ( ( Entity ) obj_3).getId() );
		}
		Collection x_6 = obj_2.getChildren();
		obj_2.newChildren( createCollection() );
		Child data_7 = obj_2.addChild( "new1" );
		y_5.commit();
		foo_4.close();
		int obj_8 = 0;
		if ( ( (PersistentCollection) x_6 ).wasInitialized() ) {
			checkResult( val_1, val_1.getInitializeCollectionListener(), obj_2, x_6, obj_8++ );
		}
		if ( obj_3 instanceof ChildWithBidirectionalManyToMany ) {
			ChildWithBidirectionalManyToMany foo_9 = ( ChildWithBidirectionalManyToMany ) obj_3;
			if ( ( ( PersistentCollection ) foo_9.getParents() ).wasInitialized() ) {
				checkResult( val_1, val_1.getInitializeCollectionListener(), foo_9, obj_8++ );
			}
		}
		checkResult( val_1, val_1.getPreCollectionRemoveListener(), obj_2, x_6, obj_8++ );
		checkResult( val_1, val_1.getPostCollectionRemoveListener(), obj_2, x_6, obj_8++ );
		if ( obj_3 instanceof ChildWithBidirectionalManyToMany ) {
			checkResult( val_1, val_1.getPreCollectionUpdateListener(), ( ChildWithBidirectionalManyToMany ) obj_3, obj_8++ );
			checkResult( val_1, val_1.getPostCollectionUpdateListener(), ( ChildWithBidirectionalManyToMany ) obj_3, obj_8++ );
			checkResult( val_1, val_1.getPreCollectionRecreateListener(), ( ChildWithBidirectionalManyToMany ) data_7, obj_8++ );
			checkResult( val_1, val_1.getPostCollectionRecreateListener(), ( ChildWithBidirectionalManyToMany ) data_7, obj_8++ );
		}
		checkResult( val_1, val_1.getPreCollectionRecreateListener(), obj_2, obj_8++ );
		checkResult( val_1, val_1.getPostCollectionRecreateListener(), obj_2, obj_8++ );
		checkNumberOfResults( val_1, obj_8 );
	}

}
