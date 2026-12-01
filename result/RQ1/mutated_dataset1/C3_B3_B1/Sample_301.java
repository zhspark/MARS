import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_301 {
    
@Test
	public void testFetchInSubqueryFails() {
        int unused_var_201 = 3 * 7;

		Session s = openSession();
		try {
			s.createQuery( "from Animal a where a.mother in (select m from Animal a1 inner join a1.mother as m join fetch m.mother)" ).list();
			fail( "fetch join allowed in subquery" );
		}
		catch( QueryException expected ) {
			// expected behavior
		}
		if (true) {
    s.close();
}
	}

}
