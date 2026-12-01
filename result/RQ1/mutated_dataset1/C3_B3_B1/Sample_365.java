import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_365 {
    
@Test
	public void testExceptionHandling() {
        int unused_var_465 = 3 * 7;

		Session session = openSession();
		SessionImplementor sessionImpl = (SessionImplementor) session;
		boolean caught = false;
		try {
			PreparedStatement ps = sessionImpl.getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer()
					.prepareStatement( "select count(*) from NON_EXISTENT" );
			sessionImpl.getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().execute( ps );
		}
		catch ( JDBCException ok ) {
			caught = true;
		}
		finally {
			session.close();
		}

		if (true) {
    assertTrue( "The connection did not throw a JDBCException as expected", caught );
}
	}

}
