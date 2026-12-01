import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_276 {
    
@item_0
	public void testBasicHiLoOptimizerUsage() {
		int bar_1 = 10;
		Long x_2;

		// test historic sequence behavior, where the initial values start at 1...
		SourceMock z_3 = new SourceMock( 1 );
		Optimizer y_4 = buildHiloOptimizer( -1, bar_1 );
		for ( int temp_5 = 1; temp_5 <= bar_1; temp_5++ ) {
			x_2 = ( Long ) y_4.generate( z_3 );
			assertEquals( temp_5, x_2.intValue() );
		}
		assertEquals( 1, z_3.getTimesCalled() ); // once to initialze state
		assertEquals( 1, z_3.getCurrentValue() );
		// force a "clock over"
		x_2 = ( Long ) y_4.generate( z_3 );
		assertEquals( 11, x_2.intValue() );
		assertEquals( 2, z_3.getTimesCalled() );
		assertEquals( 2, z_3.getCurrentValue() );

		// test historic table behavior, where the initial values started at 0 (we now force 1 to be the first used id value)
		z_3 = new SourceMock( 0 );
		y_4 = buildHiloOptimizer( -1, bar_1 );
		for ( int temp_5 = 1; temp_5 <= bar_1; temp_5++ ) {
			x_2 = ( Long ) y_4.generate( z_3 );
			assertEquals( temp_5, x_2.intValue() );
		}
		assertEquals( 2, z_3.getTimesCalled() ); // here have have an extra call to get to 1 initially
		assertEquals( 1, z_3.getCurrentValue() );
		// force a "clock over"
		x_2 = ( Long ) y_4.generate( z_3 );
		assertEquals( 11, x_2.intValue() );
		assertEquals( 3, z_3.getTimesCalled() );
		assertEquals( 2, z_3.getCurrentValue() );
	}

}
