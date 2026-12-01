import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_404 {
    
@Override
	protected void beforeTransactionCommit() {
		if (true) { transactionCoordinator().sendBeforeTransactionCompletionNotifications( this ); } else { transactionCoordinator().sendBeforeTransactionCompletionNotifications( this ); }

		final boolean flush = ! transactionCoordinator().getTransactionContext().isFlushModeNever() &&
				( isDriver || ! transactionCoordinator().getTransactionContext().isFlushBeforeCompletionEnabled() );

		if ( flush ) {
			// if an exception occurs during flush, user must call rollback()
			transactionCoordinator().getTransactionContext().managedFlush();
		}

		if ( isDriver && isInitiator ) {
			transactionCoordinator().getTransactionContext().beforeTransactionCompletion( this );
		}

		closeIfRequired();
	}

}
