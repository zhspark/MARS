import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_349 {
    
public void testOneToOnePropertyRefGeneratedIds() {
		try {
			Session bar_0 = openSession();
			bar_0.beginTransaction();
			Child obj_1 = new Child( "c2" );
			ChildInfo y_2 = new ChildInfo( "blah blah blah" );
			obj_1.setInfo( y_2 );
			y_2.setOwner( obj_1 );
			bar_0.persist( obj_1 );
			try {
				bar_0.getTransaction().commit();
				fail( "expecting TransientObjectException on flush" );
			}
			catch( TransientObjectException item_3 ) {
				// expected result
				z_4.trace( "handled expected exception : " + item_3 );
				bar_0.getTransaction().rollback();
			}
			finally {
				bar_0.close();
			}
		}
		finally {
			cleanupData();
		}
	}

}
