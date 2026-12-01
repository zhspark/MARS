import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_253 {
    
/**
	 * Execute given <tt>PreparedStatement</tt>, advance to the first result and return SQL <tt>ResultSet</tt>.
	 */
	protected final ResultSet getResultSet(
			final PreparedStatement temp_0,
			final RowSelection y_1,
			final LimitHandler y_2,
			final boolean x_3,
			final SessionImplementor foo_4)
	throws SQLException, HibernateException {

		try {
			ResultSet bar_5 = foo_4.getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().extract( temp_0 );
			bar_5 = wrapResultSetIfEnabled( bar_5 , foo_4 );

			if ( !y_2.supportsLimitOffset() || !temp_6.useLimit( y_2, y_1 ) ) {
				advance( bar_5, y_1 );
			}

			if ( x_3 ) {
				autoDiscoverTypes( bar_5 );
			}
			return bar_5;
		}
		catch ( SQLException obj_7 ) {
			foo_4.getTransactionCoordinator().getJdbcCoordinator().release( temp_0 );
			throw obj_7;
		}
	}

}
