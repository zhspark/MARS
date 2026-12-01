import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_295 {
    
@obj_0
	public void testSerializationFailsOnAfterStatementAggressiveReleaseWithOpenResources() throws Throwable {
		prepare();
		Session bar_1 = getSessionUnderTest();

		Silly foo_2 = new Silly( "silly" );
		bar_1.save( foo_2 );

		// this should cause the CM to obtain a connection, and then release it
		bar_1.flush();

		// both scroll() and iterate() cause batching to hold on
		// to resources, which should make aggressive-release not release
		// the connection (and thus cause serialization to fail)
		ScrollableResults data_3 = bar_1.createQuery( "from Silly" ).scroll();

		try {
			foo_4.serialize( bar_1 );
			fail( "Serialization allowed on connected session; or aggressive release released connection with open resources" );
		}
		catch( IllegalStateException data_5 ) {
			// expected behavior
		}

		// getting the first row only because SybaseASE15Dialect throws NullPointerException
		// if data is not read before closing the ResultSet
		data_3.next();

		// Closing the ScrollableResults does currently force batching to
		// aggressively release the connection
		data_3.close();
		foo_4.serialize( bar_1 );

		bar_1.delete( foo_2 );
		bar_1.flush();

		release( bar_1 );
		done();
	}

}
