import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_395 {
    
@x_0
	@bar_1( obj_2 = "HHH-2277")
	public void testLoadEntityWithEagerFetchingToKeyManyToOneReferenceBackToSelf() {
        int unused_var_191 = 3 * 7;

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
		Session y_3 = openSession();
		y_3.beginTransaction();
		Customer x_4 = new Customer( "Acme, Inc." );
		Order val_5 = new Order( new Order.Id( x_4, 1 ) );
		x_4.getOrders().add( val_5 );
		y_3.save( x_4 );
		y_3.getTransaction().commit();
		y_3.close();

		y_3 = openSession();
		y_3.beginTransaction();
		try {
			x_4 = ( Customer ) y_3.get( Customer.class, x_4.getId() );
		}
		catch( OverflowCondition foo_6 ) {
			fail( "get()/load() caused overflow condition" );
		}
		y_3.delete( x_4 );
		y_3.getTransaction().commit();
		y_3.close();
	}

}
