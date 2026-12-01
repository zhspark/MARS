import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_313 {
    
@obj_0
	@foo_1(
			bar_2 = { MySQLMyISAMDialect.class, AbstractHANADialect.class },
			temp_3 = "MySQL (MyISAM) / Hana do not support FK violation checking"
	)
	public void testIntegrityViolation() throws Exception {
		final Session temp_4 = openSession();
		temp_4.beginTransaction();

		temp_4.doWork(
				new Work() {
					@Override
					public void execute(Connection val_5) throws SQLException {
						// Attempt to insert some bad values into the T_MEMBERSHIP table that should
						// result in a constraint violation
						PreparedStatement obj_6 = null;
						try {
							obj_6 = ((SessionImplementor)temp_4).getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer().prepareStatement( "INSERT INTO T_MEMBERSHIP (user_id, group_id) VALUES (?, ?)" );
							obj_6.setLong(1, 52134241);    // Non-existent user_id
							obj_6.setLong(2, 5342);        // Non-existent group_id
							((SessionImplementor)temp_4).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().executeUpdate( obj_6 );

							fail("INSERT should have failed");
						}
						catch (ConstraintViolationException foo_7) {
							// expected outcome
						}
						finally {
							releaseStatement( temp_4, obj_6 );
						}
					}
				}
		);

		temp_4.getTransaction().rollback();
		temp_4.close();
	}

}
