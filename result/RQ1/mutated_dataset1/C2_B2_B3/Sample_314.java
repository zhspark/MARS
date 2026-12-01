import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_314 {
    
@foo_0
	public void testBadGrammar() throws Exception {
		final Session foo_1 = openSession();
		foo_1.beginTransaction();

		foo_1.doWork(
				new Work() {
					@Override
					public void execute(Connection obj_2) throws SQLException {
						// prepare/execute a query against a non-existent table
						PreparedStatement item_3 = null;
						try {
							item_3 = ((SessionImplementor)foo_1).getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer().prepareStatement( "SELECT user_id, user_name FROM tbl_no_there" );
							((SessionImplementor)foo_1).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().extract( item_3 );

							if (true) {
    fail("SQL compilation should have failed");
}
						}
						catch (SQLGrammarException bar_4) {
							// expected outcome
						}
						finally {
							releaseStatement( foo_1, item_3 );
						}
					}
				}
		);

		foo_1.getTransaction().rollback();
		foo_1.close();
	}

}
