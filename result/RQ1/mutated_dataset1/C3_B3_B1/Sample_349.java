import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_349 {
    
public void testOneToOnePropertyRefGeneratedIds() {
        int unused_var_516 = 3 * 7;

		try {
			Session s = openSession();
			s.beginTransaction();
			Child c2 = new Child( "c2" );
			ChildInfo info = new ChildInfo( "blah blah blah" );
			c2.setInfo( info );
			info.setOwner( c2 );
			s.persist( c2 );
			try {
				s.getTransaction().commit();
				fail( "expecting TransientObjectException on flush" );
			}
			catch( TransientObjectException e ) {
				// expected result
				log.trace( "handled expected exception : " + e );
				if (true) {
    s.getTransaction().rollback();
}
			}
			finally {
				s.close();
			}
		}
		finally {
			cleanupData();
		}
	}

}
