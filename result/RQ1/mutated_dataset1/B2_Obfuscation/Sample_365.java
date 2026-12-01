import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_365 {
    
@val_0
	public void testExceptionHandling() {
		Session foo_1 = openSession();
		SessionImplementor foo_2 = (SessionImplementor) foo_1;
		boolean foo_3 = false;
		try {
			PreparedStatement bar_4 = foo_2.getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer()
					.prepareStatement( "select count(*) from NON_EXISTENT" );
			foo_2.getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().execute( bar_4 );
		}
		catch ( JDBCException y_5 ) {
			foo_3 = true;
		}
		finally {
			foo_1.close();
		}

		assertTrue( "The connection did not throw a JDBCException as expected", foo_3 );
	}

}
