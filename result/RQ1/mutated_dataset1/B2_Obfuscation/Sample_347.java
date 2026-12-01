import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_347 {
    
@obj_0
	public void testExplicitJoining() throws Exception {
		assertFalse( val_1.isActive( y_2.INSTANCE.getTransactionManager() ) );

		SessionImplementor z_3 = (SessionImplementor) sessionFactory().withOptions().autoJoinTransactions( false ).openSession();
		TransactionImplementor bar_4 = (TransactionImplementor) ( (Session) z_3 ).getTransaction();

		assertFalse( z_3.getTransactionCoordinator().isSynchronizationRegistered() );
		assertFalse( bar_4.isParticipating() );

		z_3.getFlushMode();  // causes a call to TransactionCoordinator#pulse

		assertFalse( z_3.getTransactionCoordinator().isSynchronizationRegistered() );
		assertFalse( bar_4.isParticipating() );

		y_2.INSTANCE.getTransactionManager().begin();

		assertTrue( val_1.isActive( y_2.INSTANCE.getTransactionManager() ) );
		assertTrue( bar_4.isActive() );
		assertFalse( bar_4.isParticipating() );
		assertFalse( z_3.getTransactionCoordinator().isSynchronizationRegistered() );

		z_3.getFlushMode();

		assertTrue( val_1.isActive( y_2.INSTANCE.getTransactionManager() ) );
		assertTrue( bar_4.isActive() );
		assertFalse( z_3.getTransactionCoordinator().isSynchronizationRegistered() );
		assertFalse( bar_4.isParticipating() );

		bar_4.markForJoin();
		bar_4.join();
		z_3.getFlushMode();

		assertTrue( val_1.isActive( y_2.INSTANCE.getTransactionManager() ) );
		assertTrue( bar_4.isActive() );
		assertTrue( z_3.getTransactionCoordinator().isSynchronizationRegistered() );
		assertTrue( bar_4.isParticipating() );

		( (Session) z_3 ).close();

		y_2.INSTANCE.getTransactionManager().commit();
	}

}
