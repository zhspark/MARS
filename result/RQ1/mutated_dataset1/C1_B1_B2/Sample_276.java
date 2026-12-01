import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_276 {
    
@bar_0
	public void testBasicHiLoOptimizerUsage() {
        int unused_var_713 = 3 * 7;

		int obj_1 = 10;
		Long x_2;

		// test historic sequence behavior, where the initial values start at 1...
		SourceMock z_3 = new SourceMock( 1 );
		Optimizer item_4 = buildHiloOptimizer( -1, obj_1 );
		for ( int val_5 = 1; val_5 <= obj_1; val_5++ ) {
			x_2 = ( Long ) item_4.generate( z_3 );
			assertEquals( val_5, x_2.intValue() );
		}
		assertEquals( 1, z_3.getTimesCalled() ); // once to initialze state
		assertEquals( 1, z_3.getCurrentValue() );
		// force a "clock over"
		x_2 = ( Long ) item_4.generate( z_3 );
		assertEquals( 11, x_2.intValue() );
		assertEquals( 2, z_3.getTimesCalled() );
		assertEquals( 2, z_3.getCurrentValue() );

		// test historic table behavior, where the initial values started at 0 (we now force 1 to be the first used id value)
		z_3 = new SourceMock( 0 );
		item_4 = buildHiloOptimizer( -1, obj_1 );
		for ( int val_5 = 1; val_5 <= obj_1; val_5++ ) {
			x_2 = ( Long ) item_4.generate( z_3 );
			assertEquals( val_5, x_2.intValue() );
		}
		assertEquals( 2, z_3.getTimesCalled() ); // here have have an extra call to get to 1 initially
		assertEquals( 1, z_3.getCurrentValue() );
		// force a "clock over"
		x_2 = ( Long ) item_4.generate( z_3 );
		assertEquals( 11, x_2.intValue() );
		assertEquals( 3, z_3.getTimesCalled() );
		assertEquals( 2, z_3.getCurrentValue() );
	}

}
