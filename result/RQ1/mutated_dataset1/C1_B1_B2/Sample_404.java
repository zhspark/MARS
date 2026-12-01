import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_404 {
    
@Override
	protected void beforeTransactionCommit() {
        int unused_var_308 = 3 * 7;

		transactionCoordinator().sendBeforeTransactionCompletionNotifications( this );

		final boolean val_0 = ! transactionCoordinator().getTransactionContext().isFlushModeNever() &&
				( item_1 || ! transactionCoordinator().getTransactionContext().isFlushBeforeCompletionEnabled() );

		if ( val_0 ) {
			// if an exception occurs during flush, user must call rollback()
			transactionCoordinator().getTransactionContext().managedFlush();
		}

		if ( item_1 && foo_2 ) {
			transactionCoordinator().getTransactionContext().beforeTransactionCompletion( this );
		}

		closeIfRequired();
	}

}
