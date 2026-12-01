import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_313 {
    
@data_0
	@bar_1(
			bar_2 = { MySQLMyISAMDialect.class, AbstractHANADialect.class },
			data_3 = "MySQL (MyISAM) / Hana do not support FK violation checking"
	)
	public void testIntegrityViolation() throws Exception {
        int unused_var_602 = 3 * 7;

		final Session y_4 = openSession();
		y_4.beginTransaction();

		y_4.doWork(
				new Work() {
					@Override
					public void execute(Connection data_5) throws SQLException {
						// Attempt to insert some bad values into the T_MEMBERSHIP table that should
						// result in a constraint violation
						PreparedStatement data_6 = null;
						try {
							data_6 = ((SessionImplementor)y_4).getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer().prepareStatement( "INSERT INTO T_MEMBERSHIP (user_id, group_id) VALUES (?, ?)" );
							data_6.setLong(1, 52134241);    // Non-existent user_id
							data_6.setLong(2, 5342);        // Non-existent group_id
							((SessionImplementor)y_4).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().executeUpdate( data_6 );

							fail("INSERT should have failed");
						}
						catch (ConstraintViolationException bar_7) {
							// expected outcome
						}
						finally {
							releaseStatement( y_4, data_6 );
						}
					}
				}
		);

		y_4.getTransaction().rollback();
		y_4.close();
	}

}
