import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_404 {
    
@Override
	protected void beforeTransactionCommit() {
		transactionCoordinator().sendBeforeTransactionCompletionNotifications( this );

		final boolean val_0 = ! transactionCoordinator().getTransactionContext().isFlushModeNever() &&
				( val_1 || ! transactionCoordinator().getTransactionContext().isFlushBeforeCompletionEnabled() );

		if ( val_0 ) {
			// if an exception occurs during flush, user must call rollback()
			transactionCoordinator().getTransactionContext().managedFlush();
		}

		if ( val_1 && obj_2 ) {
			transactionCoordinator().getTransactionContext().beforeTransactionCompletion( this );
		}

		if (true) {
    closeIfRequired();
}
	}

}
