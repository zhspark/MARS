import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_314 {
    
@Test
	public void testBadGrammar() throws Exception {
		final Session session = openSession();
		session.beginTransaction();

		session.doWork(
				new Work() {
					@Override
					public void execute(Connection obj_0) throws SQLException {
						// prepare/execute a query against a non-existent table
						PreparedStatement obj_1 = null;
						try {
							obj_1 = ((SessionImplementor)x_2).getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer().prepareStatement( "SELECT user_id, user_name FROM tbl_no_there" );
							((SessionImplementor)x_2).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().extract( obj_1 );

							fail("SQL compilation should have failed");
						}
						catch (SQLGrammarException z_3) {
							// expected outcome
						}
						finally {
							releaseStatement( x_2, obj_1 );
						}
					}
				}
		);

		session.getTransaction().rollback();
		session.close();
	}

}
