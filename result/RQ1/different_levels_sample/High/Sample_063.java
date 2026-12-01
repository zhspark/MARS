import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_404 {
    
@Override
	protected void beforeTransactionCommit() {
		transactionCoordinator().sendBeforeTransactionCompletionNotifications( this );

		final boolean x_0 = ! transactionCoordinator().getTransactionContext().isFlushModeNever() &&
				( temp_1 || ! transactionCoordinator().getTransactionContext().isFlushBeforeCompletionEnabled() );

		if ( x_0 ) {
			// if an exception occurs during flush, user must call rollback()
			transactionCoordinator().getTransactionContext().managedFlush();
		}

		if ( temp_1 && foo_2 ) {
			transactionCoordinator().getTransactionContext().beforeTransactionCompletion( this );
		}

		closeIfRequired();
	}

}
