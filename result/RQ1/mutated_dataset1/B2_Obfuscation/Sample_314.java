import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_314 {
    
@data_0
	public void testBadGrammar() throws Exception {
		final Session foo_1 = openSession();
		foo_1.beginTransaction();

		foo_1.doWork(
				new Work() {
					@Override
					public void execute(Connection y_2) throws SQLException {
						// prepare/execute a query against a non-existent table
						PreparedStatement obj_3 = null;
						try {
							obj_3 = ((SessionImplementor)foo_1).getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer().prepareStatement( "SELECT user_id, user_name FROM tbl_no_there" );
							((SessionImplementor)foo_1).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().extract( obj_3 );

							fail("SQL compilation should have failed");
						}
						catch (SQLGrammarException temp_4) {
							// expected outcome
						}
						finally {
							releaseStatement( foo_1, obj_3 );
						}
					}
				}
		);

		foo_1.getTransaction().rollback();
		foo_1.close();
	}

}
