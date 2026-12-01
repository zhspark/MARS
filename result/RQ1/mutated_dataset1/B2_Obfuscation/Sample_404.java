import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_404 {
    
@Override
	protected void beforeTransactionCommit() {
		transactionCoordinator().sendBeforeTransactionCompletionNotifications( this );

		final boolean item_0 = ! transactionCoordinator().getTransactionContext().isFlushModeNever() &&
				( bar_1 || ! transactionCoordinator().getTransactionContext().isFlushBeforeCompletionEnabled() );

		if ( item_0 ) {
			// if an exception occurs during flush, user must call rollback()
			transactionCoordinator().getTransactionContext().managedFlush();
		}

		if ( bar_1 && x_2 ) {
			transactionCoordinator().getTransactionContext().beforeTransactionCompletion( this );
		}

		closeIfRequired();
	}

}
