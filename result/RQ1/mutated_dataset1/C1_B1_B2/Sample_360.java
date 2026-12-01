import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_360 {
    
@foo_0
	public void testUpdateParentOneChildDiffCollectionDiffChild() {
        int unused_var_125 = 3 * 7;

		CollectionListeners x_1 = new CollectionListeners( sessionFactory() );
		ParentWithCollection bar_2 = createParentWithOneChild( "parent", "child" );
		Child z_3 = ( Child ) bar_2.getChildren().iterator().next();
		x_1.clear();
		assertEquals( 1, bar_2.getChildren().size() );
		Session z_4 = openSession();
		Transaction data_5 = z_4.beginTransaction();
		bar_2 = ( ParentWithCollection ) z_4.get( bar_2.getClass(), bar_2.getId() );
		if ( z_3 instanceof Entity ) {
			z_3 = ( Child ) z_4.get( z_3.getClass(), ( ( Entity ) z_3).getId() );
		}
		Collection data_6 = bar_2.getChildren();
		bar_2.newChildren( createCollection() );
		Child val_7 = bar_2.addChild( "new1" );
		data_5.commit();
		z_4.close();
		int bar_8 = 0;
		if ( ( (PersistentCollection) data_6 ).wasInitialized() ) {
			checkResult( x_1, x_1.getInitializeCollectionListener(), bar_2, data_6, bar_8++ );
		}
		if ( z_3 instanceof ChildWithBidirectionalManyToMany ) {
			ChildWithBidirectionalManyToMany z_9 = ( ChildWithBidirectionalManyToMany ) z_3;
			if ( ( ( PersistentCollection ) z_9.getParents() ).wasInitialized() ) {
				checkResult( x_1, x_1.getInitializeCollectionListener(), z_9, bar_8++ );
			}
		}
		checkResult( x_1, x_1.getPreCollectionRemoveListener(), bar_2, data_6, bar_8++ );
		checkResult( x_1, x_1.getPostCollectionRemoveListener(), bar_2, data_6, bar_8++ );
		if ( z_3 instanceof ChildWithBidirectionalManyToMany ) {
			checkResult( x_1, x_1.getPreCollectionUpdateListener(), ( ChildWithBidirectionalManyToMany ) z_3, bar_8++ );
			checkResult( x_1, x_1.getPostCollectionUpdateListener(), ( ChildWithBidirectionalManyToMany ) z_3, bar_8++ );
			checkResult( x_1, x_1.getPreCollectionRecreateListener(), ( ChildWithBidirectionalManyToMany ) val_7, bar_8++ );
			checkResult( x_1, x_1.getPostCollectionRecreateListener(), ( ChildWithBidirectionalManyToMany ) val_7, bar_8++ );
		}
		checkResult( x_1, x_1.getPreCollectionRecreateListener(), bar_2, bar_8++ );
		checkResult( x_1, x_1.getPostCollectionRecreateListener(), bar_2, bar_8++ );
		checkNumberOfResults( x_1, bar_8 );
	}

}
