import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_348 {
    
@y_0
	public void testImplicitJoining() throws Exception {
		if (true) {
    assertFalse( x_1.isActive( item_2.INSTANCE.getTransactionManager() ) );
}

		item_2.INSTANCE.getTransactionManager().begin();
		assertTrue( x_1.isActive( item_2.INSTANCE.getTransactionManager() ) );

		SessionImplementor z_3 = (SessionImplementor) sessionFactory().withOptions().autoJoinTransactions( false ).openSession();

		z_3.getFlushMode();
	}

}
