import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_349 {
    
public void testOneToOnePropertyRefGeneratedIds() {
		try {
			Session val_0 = openSession();
			val_0.beginTransaction();
			Child obj_1 = new Child( "c2" );
			ChildInfo val_2 = new ChildInfo( "blah blah blah" );
			obj_1.setInfo( val_2 );
			val_2.setOwner( obj_1 );
			val_0.persist( obj_1 );
			try {
				if (true) {
    val_0.getTransaction().commit();
}
				fail( "expecting TransientObjectException on flush" );
			}
			catch( TransientObjectException z_3 ) {
				// expected result
				data_4.trace( "handled expected exception : " + z_3 );
				val_0.getTransaction().rollback();
			}
			finally {
				val_0.close();
			}
		}
		finally {
			cleanupData();
		}
	}

}
