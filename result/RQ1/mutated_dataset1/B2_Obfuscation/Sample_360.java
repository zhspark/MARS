import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_360 {
    
@z_0
	public void testUpdateParentOneChildDiffCollectionDiffChild() {
		CollectionListeners x_1 = new CollectionListeners( sessionFactory() );
		ParentWithCollection item_2 = createParentWithOneChild( "parent", "child" );
		Child x_3 = ( Child ) item_2.getChildren().iterator().next();
		x_1.clear();
		assertEquals( 1, item_2.getChildren().size() );
		Session item_4 = openSession();
		Transaction y_5 = item_4.beginTransaction();
		item_2 = ( ParentWithCollection ) item_4.get( item_2.getClass(), item_2.getId() );
		if ( x_3 instanceof Entity ) {
			x_3 = ( Child ) item_4.get( x_3.getClass(), ( ( Entity ) x_3).getId() );
		}
		Collection obj_6 = item_2.getChildren();
		item_2.newChildren( createCollection() );
		Child item_7 = item_2.addChild( "new1" );
		y_5.commit();
		item_4.close();
		int bar_8 = 0;
		if ( ( (PersistentCollection) obj_6 ).wasInitialized() ) {
			checkResult( x_1, x_1.getInitializeCollectionListener(), item_2, obj_6, bar_8++ );
		}
		if ( x_3 instanceof ChildWithBidirectionalManyToMany ) {
			ChildWithBidirectionalManyToMany x_9 = ( ChildWithBidirectionalManyToMany ) x_3;
			if ( ( ( PersistentCollection ) x_9.getParents() ).wasInitialized() ) {
				checkResult( x_1, x_1.getInitializeCollectionListener(), x_9, bar_8++ );
			}
		}
		checkResult( x_1, x_1.getPreCollectionRemoveListener(), item_2, obj_6, bar_8++ );
		checkResult( x_1, x_1.getPostCollectionRemoveListener(), item_2, obj_6, bar_8++ );
		if ( x_3 instanceof ChildWithBidirectionalManyToMany ) {
			checkResult( x_1, x_1.getPreCollectionUpdateListener(), ( ChildWithBidirectionalManyToMany ) x_3, bar_8++ );
			checkResult( x_1, x_1.getPostCollectionUpdateListener(), ( ChildWithBidirectionalManyToMany ) x_3, bar_8++ );
			checkResult( x_1, x_1.getPreCollectionRecreateListener(), ( ChildWithBidirectionalManyToMany ) item_7, bar_8++ );
			checkResult( x_1, x_1.getPostCollectionRecreateListener(), ( ChildWithBidirectionalManyToMany ) item_7, bar_8++ );
		}
		checkResult( x_1, x_1.getPreCollectionRecreateListener(), item_2, bar_8++ );
		checkResult( x_1, x_1.getPostCollectionRecreateListener(), item_2, bar_8++ );
		checkNumberOfResults( x_1, bar_8 );
	}

}
