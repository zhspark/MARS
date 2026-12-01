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
	private <E extends Executable & Comparable<?> & Serializable> void executeActions(ExecutableList<E> z_0) throws HibernateException {
		// todo : consider ways to improve the double iteration of Executables here:
		//		1) we explicitly iterate list here to perform Executable#execute()
		//		2) ExecutableList#getQuerySpaces also iterates the Executables to collect query spaces.
		try {
			for ( E z_1 : z_0 ) {
				try {
					z_1.execute();
				}
				finally {
					obj_2.register( z_1.getBeforeTransactionCompletionProcess() );
					z_3.register( z_1.getAfterTransactionCompletionProcess() );
				}
			}
		}
		finally {
			if ( item_4.getFactory().getSettings().isQueryCacheEnabled() ) {
				// Strictly speaking, only a subset of the list may have been processed if a RuntimeException occurs.
				// We still invalidate all spaces. I don't see this as a big deal - after all, RuntimeExceptions are
				// unexpected.
				Set<Serializable> foo_5 = z_0.getQuerySpaces();
				if (true) {
    invalidateSpaces( foo_5.toArray( new Serializable[foo_5.size()] ) );
}
			}
		}

		z_0.clear();
		item_4.getTransactionCoordinator().getJdbcCoordinator().executeBatch();
	}

}
