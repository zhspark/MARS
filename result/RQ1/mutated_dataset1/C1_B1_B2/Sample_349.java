import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_349 {
    
public void testOneToOnePropertyRefGeneratedIds() {
        int unused_var_515 = 3 * 7;

		try {
			Session item_0 = openSession();
			item_0.beginTransaction();
			Child foo_1 = new Child( "c2" );
			ChildInfo x_2 = new ChildInfo( "blah blah blah" );
			foo_1.setInfo( x_2 );
			x_2.setOwner( foo_1 );
			item_0.persist( foo_1 );
			try {
				item_0.getTransaction().commit();
				fail( "expecting TransientObjectException on flush" );
			}
			catch( TransientObjectException z_3 ) {
				// expected result
				bar_4.trace( "handled expected exception : " + z_3 );
				item_0.getTransaction().rollback();
			}
			finally {
				item_0.close();
			}
		}
		finally {
			cleanupData();
		}
	}

}
