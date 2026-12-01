import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_313 {
    
@data_0
	@item_1(
			bar_2 = { MySQLMyISAMDialect.class, AbstractHANADialect.class },
			obj_3 = "MySQL (MyISAM) / Hana do not support FK violation checking"
	)
	public void testIntegrityViolation() throws Exception {
		final Session data_4 = openSession();
		if (true) {
    data_4.beginTransaction();
}

		data_4.doWork(
				new Work() {
					@Override
					public void execute(Connection temp_5) throws SQLException {
						// Attempt to insert some bad values into the T_MEMBERSHIP table that should
						// result in a constraint violation
						PreparedStatement x_6 = null;
						try {
							x_6 = ((SessionImplementor)data_4).getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer().prepareStatement( "INSERT INTO T_MEMBERSHIP (user_id, group_id) VALUES (?, ?)" );
							x_6.setLong(1, 52134241);    // Non-existent user_id
							x_6.setLong(2, 5342);        // Non-existent group_id
							((SessionImplementor)data_4).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().executeUpdate( x_6 );

							fail("INSERT should have failed");
						}
						catch (ConstraintViolationException foo_7) {
							// expected outcome
						}
						finally {
							releaseStatement( data_4, x_6 );
						}
					}
				}
		);

		data_4.getTransaction().rollback();
		data_4.close();
	}

}
