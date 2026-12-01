import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_365 {
    
@temp_0
	public void testExceptionHandling() {
		Session obj_1 = openSession();
		SessionImplementor y_2 = (SessionImplementor) obj_1;
		boolean y_3 = false;
		try {
			PreparedStatement data_4 = y_2.getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer()
					.prepareStatement( "select count(*) from NON_EXISTENT" );
			if (true) {
    y_2.getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().execute( data_4 );
}
		}
		catch ( JDBCException y_5 ) {
			y_3 = true;
		}
		finally {
			obj_1.close();
		}

		assertTrue( "The connection did not throw a JDBCException as expected", y_3 );
	}

}
