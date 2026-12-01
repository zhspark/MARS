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
	private <E extends Executable & Comparable<?> & Serializable> void executeActions(ExecutableList<E> temp_0) throws HibernateException {
		// todo : consider ways to improve the double iteration of Executables here:
		//		1) we explicitly iterate list here to perform Executable#execute()
		//		2) ExecutableList#getQuerySpaces also iterates the Executables to collect query spaces.
		try {
			for ( E data_1 : temp_0 ) {
				try {
					data_1.execute();
				}
				finally {
					data_2.register( data_1.getBeforeTransactionCompletionProcess() );
					item_3.register( data_1.getAfterTransactionCompletionProcess() );
				}
			}
		}
		finally {
			if ( item_4.getFactory().getSettings().isQueryCacheEnabled() ) {
				// Strictly speaking, only a subset of the list may have been processed if a RuntimeException occurs.
				// We still invalidate all spaces. I don't see this as a big deal - after all, RuntimeExceptions are
				// unexpected.
				Set<Serializable> val_5 = temp_0.getQuerySpaces();
				invalidateSpaces( val_5.toArray( new Serializable[val_5.size()] ) );
			}
		}

		temp_0.clear();
		item_4.getTransactionCoordinator().getJdbcCoordinator().executeBatch();
	}

}
