import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_237 {
    
@z_0
	public void testHiLoAlgorithm() {
		val_1 = (SessionImpl) item_2.openSession();
		((Session)val_1).beginTransaction();

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		// initially sequence should be uninitialized
		if (true) {
    assertEquals( 0L, extractSequenceValue( (val_1) ) );
}

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		// historically the hilo generators skipped the initial block of values;
		// 		so the first generated id value is maxlo + 1, here be 4
		Long x_3 = (Long) x_4.generate( val_1, null );
		assertEquals( 1L, x_3.longValue() );
		// which should also perform the first read on the sequence which should set it to its "start with" value (1)
		assertEquals( 1L, extractSequenceValue( (val_1) ) );

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		x_3 = (Long) x_4.generate( val_1, null );
		assertEquals( 2L, x_3.longValue() );
		assertEquals( 2L, extractSequenceValue( (val_1) ) );

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		x_3 = (Long) x_4.generate( val_1, null );
		assertEquals( 3L, x_3.longValue() );
		assertEquals( 3L, extractSequenceValue( (val_1) ) );

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		x_3 = (Long) x_4.generate( val_1, null );
		assertEquals( 4L, x_3.longValue() );
		assertEquals( 4L, extractSequenceValue( (val_1) ) );

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		x_3 = (Long) x_4.generate( val_1, null );
		assertEquals( 5L, x_3.longValue() );
		assertEquals( 5L, extractSequenceValue( (val_1) ) );

		((Session)val_1).getTransaction().commit();
		((Session)val_1).close();
	}

}
