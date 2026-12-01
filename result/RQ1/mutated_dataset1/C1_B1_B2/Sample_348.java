import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_348 {
    
@val_0
	public void testImplicitJoining() throws Exception {
        int unused_var_674 = 3 * 7;

		assertFalse( obj_1.isActive( item_2.INSTANCE.getTransactionManager() ) );

		item_2.INSTANCE.getTransactionManager().begin();
		assertTrue( obj_1.isActive( item_2.INSTANCE.getTransactionManager() ) );

		SessionImplementor z_3 = (SessionImplementor) sessionFactory().withOptions().autoJoinTransactions( false ).openSession();

		z_3.getFlushMode();
	}

}
