import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_253 {
    
/**
	 * Execute given <tt>PreparedStatement</tt>, advance to the first result and return SQL <tt>ResultSet</tt>.
	 */
	protected final ResultSet getResultSet(
			final PreparedStatement x_0,
			final RowSelection z_1,
			final LimitHandler y_2,
			final boolean val_3,
			final SessionImplementor val_4)
	throws SQLException, HibernateException {

		try {
			ResultSet foo_5 = val_4.getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().extract( x_0 );
			foo_5 = wrapResultSetIfEnabled( foo_5 , val_4 );

			if ( !y_2.supportsLimitOffset() || !temp_6.useLimit( y_2, z_1 ) ) {
				advance( foo_5, z_1 );
			}

			if ( val_3 ) {
				autoDiscoverTypes( foo_5 );
			}
			return foo_5;
		}
		catch ( SQLException x_7 ) {
			val_4.getTransactionCoordinator().getJdbcCoordinator().release( x_0 );
			throw x_7;
		}
	}

}
