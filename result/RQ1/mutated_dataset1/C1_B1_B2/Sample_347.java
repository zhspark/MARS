import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_347 {
    
@y_0
	public void testExplicitJoining() throws Exception {
        int unused_var_293 = 3 * 7;

		assertFalse( x_1.isActive( y_2.INSTANCE.getTransactionManager() ) );

		SessionImplementor data_3 = (SessionImplementor) sessionFactory().withOptions().autoJoinTransactions( false ).openSession();
		TransactionImplementor obj_4 = (TransactionImplementor) ( (Session) data_3 ).getTransaction();

		assertFalse( data_3.getTransactionCoordinator().isSynchronizationRegistered() );
		assertFalse( obj_4.isParticipating() );

		data_3.getFlushMode();  // causes a call to TransactionCoordinator#pulse

		assertFalse( data_3.getTransactionCoordinator().isSynchronizationRegistered() );
		assertFalse( obj_4.isParticipating() );

		y_2.INSTANCE.getTransactionManager().begin();

		assertTrue( x_1.isActive( y_2.INSTANCE.getTransactionManager() ) );
		assertTrue( obj_4.isActive() );
		assertFalse( obj_4.isParticipating() );
		assertFalse( data_3.getTransactionCoordinator().isSynchronizationRegistered() );

		data_3.getFlushMode();

		assertTrue( x_1.isActive( y_2.INSTANCE.getTransactionManager() ) );
		assertTrue( obj_4.isActive() );
		assertFalse( data_3.getTransactionCoordinator().isSynchronizationRegistered() );
		assertFalse( obj_4.isParticipating() );

		obj_4.markForJoin();
		obj_4.join();
		data_3.getFlushMode();

		assertTrue( x_1.isActive( y_2.INSTANCE.getTransactionManager() ) );
		assertTrue( obj_4.isActive() );
		assertTrue( data_3.getTransactionCoordinator().isSynchronizationRegistered() );
		assertTrue( obj_4.isParticipating() );

		( (Session) data_3 ).close();

		y_2.INSTANCE.getTransactionManager().commit();
	}

}
