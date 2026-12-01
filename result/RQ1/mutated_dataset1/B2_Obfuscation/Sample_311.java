import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_311 {
    
@y_0
	public void testFilterApplicationOnHqlQueryWithImplicitSubqueryContainingPositionalParameter() {
		TestData temp_1 = new TestData();
		temp_1.prepare();

		Session val_2 = openSession();
		val_2.beginTransaction();

		final String bar_3 = "from Order o where ? in ( select sp.name from Salesperson sp )";

		// first a control-group query
		List temp_4 = val_2.createQuery( bar_3 ).setParameter( 0, "steve" ).list();
		assertEquals( 2, temp_4.size() );

		// now lets enable filters on Order...
		val_2.enableFilter( "fulfilledOrders" ).setParameter( "asOfDate", temp_1.lastMonth.getTime() );
		temp_4 = val_2.createQuery( bar_3 ).setParameter( 0, "steve" ).list();
		assertEquals( 1, temp_4.size() );

		// now, lets additionally enable filter on Salesperson.  First a valid one...
		val_2.enableFilter( "regionlist" ).setParameterList( "regions", new String[] { "APAC" } );
		temp_4 = val_2.createQuery( bar_3 ).setParameter( 0, "steve" ).list();
		assertEquals( 1, temp_4.size() );

		// ... then a silly one...
		val_2.enableFilter( "regionlist" ).setParameterList( "regions", new String[] { "gamma quadrant" } );
		temp_4 = val_2.createQuery( bar_3 ).setParameter( 0, "steve" ).list();
		assertEquals( 0, temp_4.size() );

		val_2.getTransaction().commit();
		val_2.close();

		temp_1.release();
	}

}
