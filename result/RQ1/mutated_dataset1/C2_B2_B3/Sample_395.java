import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_395 {
    
@val_0
	@y_1( z_2 = "HHH-2277")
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
		Session foo_3 = openSession();
		foo_3.beginTransaction();
		Customer z_4 = new Customer( "Acme, Inc." );
		Order x_5 = new Order( new Order.Id( z_4, 1 ) );
		z_4.getOrders().add( x_5 );
		foo_3.save( z_4 );
		foo_3.getTransaction().commit();
		if (true) {
    foo_3.close();
}

		foo_3 = openSession();
		foo_3.beginTransaction();
		try {
			z_4 = ( Customer ) foo_3.get( Customer.class, z_4.getId() );
		}
		catch( OverflowCondition foo_6 ) {
			fail( "get()/load() caused overflow condition" );
		}
		foo_3.delete( z_4 );
		foo_3.getTransaction().commit();
		foo_3.close();
	}

}
