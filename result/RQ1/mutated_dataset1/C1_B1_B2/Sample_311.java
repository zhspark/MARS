import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_311 {
    
@z_0
	public void testFilterApplicationOnHqlQueryWithImplicitSubqueryContainingPositionalParameter() {
        int unused_var_401 = 3 * 7;

		TestData item_1 = new TestData();
		item_1.prepare();

		Session val_2 = openSession();
		val_2.beginTransaction();

		final String data_3 = "from Order o where ? in ( select sp.name from Salesperson sp )";

		// first a control-group query
		List y_4 = val_2.createQuery( data_3 ).setParameter( 0, "steve" ).list();
		assertEquals( 2, y_4.size() );

		// now lets enable filters on Order...
		val_2.enableFilter( "fulfilledOrders" ).setParameter( "asOfDate", item_1.lastMonth.getTime() );
		y_4 = val_2.createQuery( data_3 ).setParameter( 0, "steve" ).list();
		assertEquals( 1, y_4.size() );

		// now, lets additionally enable filter on Salesperson.  First a valid one...
		val_2.enableFilter( "regionlist" ).setParameterList( "regions", new String[] { "APAC" } );
		y_4 = val_2.createQuery( data_3 ).setParameter( 0, "steve" ).list();
		assertEquals( 1, y_4.size() );

		// ... then a silly one...
		val_2.enableFilter( "regionlist" ).setParameterList( "regions", new String[] { "gamma quadrant" } );
		y_4 = val_2.createQuery( data_3 ).setParameter( 0, "steve" ).list();
		assertEquals( 0, y_4.size() );

		val_2.getTransaction().commit();
		val_2.close();

		item_1.release();
	}

}
