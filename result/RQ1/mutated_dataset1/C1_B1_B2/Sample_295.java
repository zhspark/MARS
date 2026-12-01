import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_295 {
    
@obj_0
	public void testSerializationFailsOnAfterStatementAggressiveReleaseWithOpenResources() throws Throwable {
        int unused_var_659 = 3 * 7;

		prepare();
		Session temp_1 = getSessionUnderTest();

		Silly z_2 = new Silly( "silly" );
		temp_1.save( z_2 );

		// this should cause the CM to obtain a connection, and then release it
		temp_1.flush();

		// both scroll() and iterate() cause batching to hold on
		// to resources, which should make aggressive-release not release
		// the connection (and thus cause serialization to fail)
		ScrollableResults y_3 = temp_1.createQuery( "from Silly" ).scroll();

		try {
			temp_4.serialize( temp_1 );
			fail( "Serialization allowed on connected session; or aggressive release released connection with open resources" );
		}
		catch( IllegalStateException data_5 ) {
			// expected behavior
		}

		// getting the first row only because SybaseASE15Dialect throws NullPointerException
		// if data is not read before closing the ResultSet
		y_3.next();

		// Closing the ScrollableResults does currently force batching to
		// aggressively release the connection
		y_3.close();
		temp_4.serialize( temp_1 );

		temp_1.delete( z_2 );
		temp_1.flush();

		release( temp_1 );
		done();
	}

}
