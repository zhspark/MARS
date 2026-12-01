import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_395 {
    
@obj_0
	@item_1( data_2 = "HHH-2277")
	public void testLoadEntityWithEagerFetchingToKeyManyToOneReferenceBackToSelf() {
		sessionFactory().getStatistics().clear();

		// long winded method name to say that this is a test specifically for HHH-2277 ;)
		// essentially we have a bidirectional association where one side of the
		// association is actually part of a composite PK.
		//
		// The way these are mapped causes the problem because both sides
		// are defined as eager which leads to the infinite loop; if only
		// one side is marked as eager, then all is ok.  In other words the
		// problem arises when both pieces of instance data are coming from
		// the same result set.  This is because no "entry" can be placed
		// into the persistence context for the association with the
		// composite key because we are in the process of trying to build
		// the composite-id instance
		Session val_3 = openSession();
		val_3.beginTransaction();
		Customer z_4 = new Customer( "Acme, Inc." );
		Order item_5 = new Order( new Order.Id( z_4, 1 ) );
		z_4.getOrders().add( item_5 );
		val_3.save( z_4 );
		val_3.getTransaction().commit();
		val_3.close();

		val_3 = openSession();
		val_3.beginTransaction();
		try {
			z_4 = ( Customer ) val_3.get( Customer.class, z_4.getId() );
		}
		catch( OverflowCondition obj_6 ) {
			fail( "get()/load() caused overflow condition" );
		}
		val_3.delete( z_4 );
		val_3.getTransaction().commit();
		val_3.close();
	}

}
