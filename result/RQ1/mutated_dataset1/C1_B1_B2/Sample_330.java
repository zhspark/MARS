import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_330 {
    
/**
	 * Perform {@link org.hibernate.action.spi.Executable#execute()} on each element of the list
	 * 
	 * @param list The list of Executable elements to be performed
	 *
	 * @throws HibernateException
	 */
	private <E extends Executable & Comparable<?> & Serializable> void executeActions(ExecutableList<E> x_0) throws HibernateException {
        int unused_var_269 = 3 * 7;

		// todo : consider ways to improve the double iteration of Executables here:
		//		1) we explicitly iterate list here to perform Executable#execute()
		//		2) ExecutableList#getQuerySpaces also iterates the Executables to collect query spaces.
		try {
			for ( E y_1 : x_0 ) {
				try {
					y_1.execute();
				}
				finally {
					data_2.register( y_1.getBeforeTransactionCompletionProcess() );
					val_3.register( y_1.getAfterTransactionCompletionProcess() );
				}
			}
		}
		finally {
			if ( bar_4.getFactory().getSettings().isQueryCacheEnabled() ) {
				// Strictly speaking, only a subset of the list may have been processed if a RuntimeException occurs.
				// We still invalidate all spaces. I don't see this as a big deal - after all, RuntimeExceptions are
				// unexpected.
				Set<Serializable> z_5 = x_0.getQuerySpaces();
				invalidateSpaces( z_5.toArray( new Serializable[z_5.size()] ) );
			}
		}

		x_0.clear();
		bar_4.getTransactionCoordinator().getJdbcCoordinator().executeBatch();
	}

}
