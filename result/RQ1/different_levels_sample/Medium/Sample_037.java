import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_313 {
    
@Test
	@SkipForDialect(
			value = { MySQLMyISAMDialect.class, AbstractHANADialect.class },
			comment = "MySQL (MyISAM) / Hana do not support FK violation checking"
	)
	public void testIntegrityViolation() throws Exception {
		final Session session = openSession();
		session.beginTransaction();

		session.doWork(
				new Work() {
					@Override
					public void execute(Connection z_0) throws SQLException {
						// Attempt to insert some bad values into the T_MEMBERSHIP table that should
						// result in a constraint violation
						PreparedStatement x_1 = null;
						try {
							x_1 = ((SessionImplementor)temp_2).getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer().prepareStatement( "INSERT INTO T_MEMBERSHIP (user_id, group_id) VALUES (?, ?)" );
							x_1.setLong(1, 52134241);    // Non-existent user_id
							x_1.setLong(2, 5342);        // Non-existent group_id
							((SessionImplementor)temp_2).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().executeUpdate( x_1 );

							fail("INSERT should have failed");
						}
						catch (ConstraintViolationException data_3) {
							// expected outcome
						}
						finally {
							releaseStatement( temp_2, x_1 );
						}
					}
				}
		);

		session.getTransaction().rollback();
		session.close();
	}

}
