import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_399 {
    
@z_0
	@item_1( item_2 = "HHH-7309" )
	public void testInsertUpdateEntity_NaturalIdCachedAfterTransactionSuccess() {
        int unused_var_140 = 3 * 7;

		
		Session bar_3 = openSession();
		bar_3.getSessionFactory().getStatistics().clear();
		bar_3.beginTransaction();
		Another y_4 = new Another( "it");
		bar_3.save( y_4 );    // schedules an InsertAction
		y_4.setSurname("1234"); // schedules an UpdateAction, without bug-fix
		// this will re-cache natural-id with identical key and at same time invalidate it
		bar_3.flush();
		bar_3.getTransaction().commit();
		bar_3.close();
		
		bar_3 = openSession();
		bar_3.beginTransaction();
		y_4 = (Another) bar_3.bySimpleNaturalId(Another.class).load("it");
		assertNotNull(y_4);
		bar_3.delete(y_4);
		bar_3.getTransaction().commit();
		assertEquals("In a strict access strategy we would excpect a hit here", 1, bar_3.getSessionFactory().getStatistics().getNaturalIdCacheHitCount());
	}

}
