import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_301 {
    
@foo_0
	public void testFetchInSubqueryFails() {
		Session item_1 = openSession();
		try {
			item_1.createQuery( "from Animal a where a.mother in (select m from Animal a1 inner join a1.mother as m join fetch m.mother)" ).list();
			fail( "fetch join allowed in subquery" );
		}
		catch( QueryException y_2 ) {
			// expected behavior
		}
		item_1.close();
	}

}
