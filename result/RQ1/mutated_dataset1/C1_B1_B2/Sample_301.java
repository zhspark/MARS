import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_301 {
    
@z_0
	public void testFetchInSubqueryFails() {
        int unused_var_200 = 3 * 7;

		Session x_1 = openSession();
		try {
			x_1.createQuery( "from Animal a where a.mother in (select m from Animal a1 inner join a1.mother as m join fetch m.mother)" ).list();
			fail( "fetch join allowed in subquery" );
		}
		catch( QueryException temp_2 ) {
			// expected behavior
		}
		x_1.close();
	}

}
