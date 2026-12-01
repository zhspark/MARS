import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_365 {
    
@obj_0
	public void testExceptionHandling() {
        int unused_var_464 = 3 * 7;

		Session y_1 = openSession();
		SessionImplementor val_2 = (SessionImplementor) y_1;
		boolean obj_3 = false;
		try {
			PreparedStatement val_4 = val_2.getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer()
					.prepareStatement( "select count(*) from NON_EXISTENT" );
			val_2.getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().execute( val_4 );
		}
		catch ( JDBCException bar_5 ) {
			obj_3 = true;
		}
		finally {
			y_1.close();
		}

		assertTrue( "The connection did not throw a JDBCException as expected", obj_3 );
	}

}
