import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_237 {
    
@foo_0
	public void testHiLoAlgorithm() {
		item_1 = (SessionImpl) obj_2.openSession();
		((Session)item_1).beginTransaction();

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		// initially sequence should be uninitialized
		assertEquals( 0L, extractSequenceValue( (item_1) ) );

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		// historically the hilo generators skipped the initial block of values;
		// 		so the first generated id value is maxlo + 1, here be 4
		Long y_3 = (Long) z_4.generate( item_1, null );
		assertEquals( 1L, y_3.longValue() );
		// which should also perform the first read on the sequence which should set it to its "start with" value (1)
		assertEquals( 1L, extractSequenceValue( (item_1) ) );

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		y_3 = (Long) z_4.generate( item_1, null );
		assertEquals( 2L, y_3.longValue() );
		assertEquals( 2L, extractSequenceValue( (item_1) ) );

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		y_3 = (Long) z_4.generate( item_1, null );
		assertEquals( 3L, y_3.longValue() );
		assertEquals( 3L, extractSequenceValue( (item_1) ) );

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		y_3 = (Long) z_4.generate( item_1, null );
		assertEquals( 4L, y_3.longValue() );
		assertEquals( 4L, extractSequenceValue( (item_1) ) );

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		y_3 = (Long) z_4.generate( item_1, null );
		assertEquals( 5L, y_3.longValue() );
		assertEquals( 5L, extractSequenceValue( (item_1) ) );

		((Session)item_1).getTransaction().commit();
		((Session)item_1).close();
	}

}
