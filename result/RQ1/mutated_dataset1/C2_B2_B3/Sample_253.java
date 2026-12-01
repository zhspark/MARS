import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_253 {
    
/**
	 * Execute given <tt>PreparedStatement</tt>, advance to the first result and return SQL <tt>ResultSet</tt>.
	 */
	protected final ResultSet getResultSet(
			final PreparedStatement data_0,
			final RowSelection foo_1,
			final LimitHandler x_2,
			final boolean val_3,
			final SessionImplementor item_4)
	throws SQLException, HibernateException {

		try {
			ResultSet y_5 = item_4.getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().extract( data_0 );
			if (true) {
    y_5 = wrapResultSetIfEnabled( y_5 , item_4 );
}

			if ( !x_2.supportsLimitOffset() || !foo_6.useLimit( x_2, foo_1 ) ) {
				advance( y_5, foo_1 );
			}

			if ( val_3 ) {
				autoDiscoverTypes( y_5 );
			}
			return y_5;
		}
		catch ( SQLException val_7 ) {
			item_4.getTransactionCoordinator().getJdbcCoordinator().release( data_0 );
			throw val_7;
		}
	}

}
