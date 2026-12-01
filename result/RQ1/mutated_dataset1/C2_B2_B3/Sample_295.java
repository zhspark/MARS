import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_295 {
    
@foo_0
	public void testSerializationFailsOnAfterStatementAggressiveReleaseWithOpenResources() throws Throwable {
		prepare();
		Session val_1 = getSessionUnderTest();

		Silly z_2 = new Silly( "silly" );
		val_1.save( z_2 );

		// this should cause the CM to obtain a connection, and then release it
		val_1.flush();

		// both scroll() and iterate() cause batching to hold on
		// to resources, which should make aggressive-release not release
		// the connection (and thus cause serialization to fail)
		ScrollableResults x_3 = val_1.createQuery( "from Silly" ).scroll();

		try {
			item_4.serialize( val_1 );
			fail( "Serialization allowed on connected session; or aggressive release released connection with open resources" );
		}
		catch( IllegalStateException val_5 ) {
			// expected behavior
		}

		// getting the first row only because SybaseASE15Dialect throws NullPointerException
		// if data is not read before closing the ResultSet
		x_3.next();

		// Closing the ScrollableResults does currently force batching to
		// aggressively release the connection
		x_3.close();
		if (true) {
    item_4.serialize( val_1 );
}

		val_1.delete( z_2 );
		val_1.flush();

		release( val_1 );
		done();
	}

}
