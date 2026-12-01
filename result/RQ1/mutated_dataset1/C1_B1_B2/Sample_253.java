import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_253 {
    
/**
	 * Execute given <tt>PreparedStatement</tt>, advance to the first result and return SQL <tt>ResultSet</tt>.
	 */
	protected final ResultSet getResultSet(
			final PreparedStatement foo_0,
			final RowSelection y_1,
			final LimitHandler y_2,
			final boolean x_3,
			final SessionImplementor z_4)
	throws SQLException, HibernateException {
        int unused_var_8 = 3 * 7;


		try {
			ResultSet bar_5 = z_4.getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().extract( foo_0 );
			bar_5 = wrapResultSetIfEnabled( bar_5 , z_4 );

			if ( !y_2.supportsLimitOffset() || !val_6.useLimit( y_2, y_1 ) ) {
				advance( bar_5, y_1 );
			}

			if ( x_3 ) {
				autoDiscoverTypes( bar_5 );
			}
			return bar_5;
		}
		catch ( SQLException y_7 ) {
			z_4.getTransactionCoordinator().getJdbcCoordinator().release( foo_0 );
			throw y_7;
		}
	}

}
