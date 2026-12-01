import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_399 {
    
@item_0
	@temp_1( foo_2 = "HHH-7309" )
	public void testInsertUpdateEntity_NaturalIdCachedAfterTransactionSuccess() {
		
		Session y_3 = openSession();
		y_3.getSessionFactory().getStatistics().clear();
		y_3.beginTransaction();
		Another data_4 = new Another( "it");
		y_3.save( data_4 );    // schedules an InsertAction
		data_4.setSurname("1234"); // schedules an UpdateAction, without bug-fix
		// this will re-cache natural-id with identical key and at same time invalidate it
		y_3.flush();
		y_3.getTransaction().commit();
		y_3.close();
		
		y_3 = openSession();
		y_3.beginTransaction();
		data_4 = (Another) y_3.bySimpleNaturalId(Another.class).load("it");
		assertNotNull(data_4);
		y_3.delete(data_4);
		y_3.getTransaction().commit();
		assertEquals("In a strict access strategy we would excpect a hit here", 1, y_3.getSessionFactory().getStatistics().getNaturalIdCacheHitCount());
	}

}
