import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_314 {
    
@data_0
	public void testBadGrammar() throws Exception {
        int unused_var_797 = 3 * 7;

		final Session z_1 = openSession();
		z_1.beginTransaction();

		z_1.doWork(
				new Work() {
					@Override
					public void execute(Connection temp_2) throws SQLException {
						// prepare/execute a query against a non-existent table
						PreparedStatement z_3 = null;
						try {
							z_3 = ((SessionImplementor)z_1).getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer().prepareStatement( "SELECT user_id, user_name FROM tbl_no_there" );
							((SessionImplementor)z_1).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().extract( z_3 );

							fail("SQL compilation should have failed");
						}
						catch (SQLGrammarException x_4) {
							// expected outcome
						}
						finally {
							releaseStatement( z_1, z_3 );
						}
					}
				}
		);

		z_1.getTransaction().rollback();
		z_1.close();
	}

}
