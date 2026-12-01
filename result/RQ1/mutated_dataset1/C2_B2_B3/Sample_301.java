import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_301 {
    
@y_0
	public void testFetchInSubqueryFails() {
		Session y_1 = openSession();
		try {
			y_1.createQuery( "from Animal a where a.mother in (select m from Animal a1 inner join a1.mother as m join fetch m.mother)" ).list();
			fail( "fetch join allowed in subquery" );
		}
		catch( QueryException val_2 ) {
			// expected behavior
		}
		if (true) {
    y_1.close();
}
	}

}
