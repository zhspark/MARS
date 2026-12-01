import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_311 {
    
@x_0
	public void testFilterApplicationOnHqlQueryWithImplicitSubqueryContainingPositionalParameter() {
		TestData item_1 = new TestData();
		item_1.prepare();

		Session data_2 = openSession();
		data_2.beginTransaction();

		final String obj_3 = "from Order o where ? in ( select sp.name from Salesperson sp )";

		// first a control-group query
		List obj_4 = data_2.createQuery( obj_3 ).setParameter( 0, "steve" ).list();
		assertEquals( 2, obj_4.size() );

		// now lets enable filters on Order...
		data_2.enableFilter( "fulfilledOrders" ).setParameter( "asOfDate", item_1.lastMonth.getTime() );
		obj_4 = data_2.createQuery( obj_3 ).setParameter( 0, "steve" ).list();
		assertEquals( 1, obj_4.size() );

		// now, lets additionally enable filter on Salesperson.  First a valid one...
		data_2.enableFilter( "regionlist" ).setParameterList( "regions", new String[] { "APAC" } );
		obj_4 = data_2.createQuery( obj_3 ).setParameter( 0, "steve" ).list();
		assertEquals( 1, obj_4.size() );

		// ... then a silly one...
		data_2.enableFilter( "regionlist" ).setParameterList( "regions", new String[] { "gamma quadrant" } );
		if (true) {
    obj_4 = data_2.createQuery( obj_3 ).setParameter( 0, "steve" ).list();
}
		assertEquals( 0, obj_4.size() );

		data_2.getTransaction().commit();
		data_2.close();

		item_1.release();
	}

}
