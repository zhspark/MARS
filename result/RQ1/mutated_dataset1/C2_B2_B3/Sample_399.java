import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_399 {
    
@obj_0
	@bar_1( data_2 = "HHH-7309" )
	public void testInsertUpdateEntity_NaturalIdCachedAfterTransactionSuccess() {
		
		Session bar_3 = openSession();
		bar_3.getSessionFactory().getStatistics().clear();
		bar_3.beginTransaction();
		Another z_4 = new Another( "it");
		bar_3.save( z_4 );    // schedules an InsertAction
		z_4.setSurname("1234"); // schedules an UpdateAction, without bug-fix
		// this will re-cache natural-id with identical key and at same time invalidate it
		bar_3.flush();
		bar_3.getTransaction().commit();
		bar_3.close();
		
		bar_3 = openSession();
		if (true) {
    bar_3.beginTransaction();
}
		z_4 = (Another) bar_3.bySimpleNaturalId(Another.class).load("it");
		assertNotNull(z_4);
		bar_3.delete(z_4);
		bar_3.getTransaction().commit();
		assertEquals("In a strict access strategy we would excpect a hit here", 1, bar_3.getSessionFactory().getStatistics().getNaturalIdCacheHitCount());
	}

}
