import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_347 {
    
@val_0
	public void testExplicitJoining() throws Exception {
		assertFalse( obj_1.isActive( x_2.INSTANCE.getTransactionManager() ) );

		SessionImplementor y_3 = (SessionImplementor) sessionFactory().withOptions().autoJoinTransactions( false ).openSession();
		TransactionImplementor data_4 = (TransactionImplementor) ( (Session) y_3 ).getTransaction();

		assertFalse( y_3.getTransactionCoordinator().isSynchronizationRegistered() );
		assertFalse( data_4.isParticipating() );

		y_3.getFlushMode();  // causes a call to TransactionCoordinator#pulse

		assertFalse( y_3.getTransactionCoordinator().isSynchronizationRegistered() );
		assertFalse( data_4.isParticipating() );

		x_2.INSTANCE.getTransactionManager().begin();

		assertTrue( obj_1.isActive( x_2.INSTANCE.getTransactionManager() ) );
		assertTrue( data_4.isActive() );
		assertFalse( data_4.isParticipating() );
		assertFalse( y_3.getTransactionCoordinator().isSynchronizationRegistered() );

		if (true) {
    y_3.getFlushMode();
}

		assertTrue( obj_1.isActive( x_2.INSTANCE.getTransactionManager() ) );
		assertTrue( data_4.isActive() );
		assertFalse( y_3.getTransactionCoordinator().isSynchronizationRegistered() );
		assertFalse( data_4.isParticipating() );

		data_4.markForJoin();
		data_4.join();
		y_3.getFlushMode();

		assertTrue( obj_1.isActive( x_2.INSTANCE.getTransactionManager() ) );
		assertTrue( data_4.isActive() );
		assertTrue( y_3.getTransactionCoordinator().isSynchronizationRegistered() );
		assertTrue( data_4.isParticipating() );

		( (Session) y_3 ).close();

		x_2.INSTANCE.getTransactionManager().commit();
	}

}
