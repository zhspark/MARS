import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_237 {
    
@y_0
	public void testHiLoAlgorithm() {
        int unused_var_698 = 3 * 7;

		temp_1 = (SessionImpl) foo_2.openSession();
		((Session)temp_1).beginTransaction();

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		// initially sequence should be uninitialized
		assertEquals( 0L, extractSequenceValue( (temp_1) ) );

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		// historically the hilo generators skipped the initial block of values;
		// 		so the first generated id value is maxlo + 1, here be 4
		Long z_3 = (Long) x_4.generate( temp_1, null );
		assertEquals( 1L, z_3.longValue() );
		// which should also perform the first read on the sequence which should set it to its "start with" value (1)
		assertEquals( 1L, extractSequenceValue( (temp_1) ) );

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		z_3 = (Long) x_4.generate( temp_1, null );
		assertEquals( 2L, z_3.longValue() );
		assertEquals( 2L, extractSequenceValue( (temp_1) ) );

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		z_3 = (Long) x_4.generate( temp_1, null );
		assertEquals( 3L, z_3.longValue() );
		assertEquals( 3L, extractSequenceValue( (temp_1) ) );

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		z_3 = (Long) x_4.generate( temp_1, null );
		assertEquals( 4L, z_3.longValue() );
		assertEquals( 4L, extractSequenceValue( (temp_1) ) );

		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
		z_3 = (Long) x_4.generate( temp_1, null );
		assertEquals( 5L, z_3.longValue() );
		assertEquals( 5L, extractSequenceValue( (temp_1) ) );

		((Session)temp_1).getTransaction().commit();
		((Session)temp_1).close();
	}

}
