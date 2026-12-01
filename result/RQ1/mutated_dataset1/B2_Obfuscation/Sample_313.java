import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_313 {
    
@foo_0
	@x_1(
			temp_2 = { MySQLMyISAMDialect.class, AbstractHANADialect.class },
			val_3 = "MySQL (MyISAM) / Hana do not support FK violation checking"
	)
	public void testIntegrityViolation() throws Exception {
		final Session z_4 = openSession();
		z_4.beginTransaction();

		z_4.doWork(
				new Work() {
					@Override
					public void execute(Connection y_5) throws SQLException {
						// Attempt to insert some bad values into the T_MEMBERSHIP table that should
						// result in a constraint violation
						PreparedStatement obj_6 = null;
						try {
							obj_6 = ((SessionImplementor)z_4).getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer().prepareStatement( "INSERT INTO T_MEMBERSHIP (user_id, group_id) VALUES (?, ?)" );
							obj_6.setLong(1, 52134241);    // Non-existent user_id
							obj_6.setLong(2, 5342);        // Non-existent group_id
							((SessionImplementor)z_4).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().executeUpdate( obj_6 );

							fail("INSERT should have failed");
						}
						catch (ConstraintViolationException bar_7) {
							// expected outcome
						}
						finally {
							releaseStatement( z_4, obj_6 );
						}
					}
				}
		);

		z_4.getTransaction().rollback();
		z_4.close();
	}

}
