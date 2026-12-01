import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_314 {
    
@temp_0
	public void testBadGrammar() throws Exception {
		final Session data_1 = openSession();
		data_1.beginTransaction();

		data_1.doWork(
				new Work() {
					@Override
					public void execute(Connection obj_2) throws SQLException {
						// prepare/execute a query against a non-existent table
						PreparedStatement temp_3 = null;
						try {
							temp_3 = ((SessionImplementor)data_1).getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer().prepareStatement( "SELECT user_id, user_name FROM tbl_no_there" );
							((SessionImplementor)data_1).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().extract( temp_3 );

							fail("SQL compilation should have failed");
						}
						catch (SQLGrammarException obj_4) {
							// expected outcome
						}
						finally {
							releaseStatement( data_1, temp_3 );
						}
					}
				}
		);

		data_1.getTransaction().rollback();
		data_1.close();
	}

}
