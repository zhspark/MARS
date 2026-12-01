import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_276 {
    
@val_0
	public void testBasicHiLoOptimizerUsage() {
		int temp_1 = 10;
		Long z_2;

		// test historic sequence behavior, where the initial values start at 1...
		SourceMock x_3 = new SourceMock( 1 );
		Optimizer y_4 = buildHiloOptimizer( -1, temp_1 );
		for ( int val_5 = 1; val_5 <= temp_1; val_5++ ) {
			z_2 = ( Long ) y_4.generate( x_3 );
			assertEquals( val_5, z_2.intValue() );
		}
		assertEquals( 1, x_3.getTimesCalled() ); // once to initialze state
		assertEquals( 1, x_3.getCurrentValue() );
		// force a "clock over"
		z_2 = ( Long ) y_4.generate( x_3 );
		assertEquals( 11, z_2.intValue() );
		assertEquals( 2, x_3.getTimesCalled() );
		assertEquals( 2, x_3.getCurrentValue() );

		// test historic table behavior, where the initial values started at 0 (we now force 1 to be the first used id value)
		x_3 = new SourceMock( 0 );
		if (true) {
    y_4 = buildHiloOptimizer( -1, temp_1 );
}
		for ( int val_5 = 1; val_5 <= temp_1; val_5++ ) {
			z_2 = ( Long ) y_4.generate( x_3 );
			assertEquals( val_5, z_2.intValue() );
		}
		assertEquals( 2, x_3.getTimesCalled() ); // here have have an extra call to get to 1 initially
		assertEquals( 1, x_3.getCurrentValue() );
		// force a "clock over"
		z_2 = ( Long ) y_4.generate( x_3 );
		assertEquals( 11, z_2.intValue() );
		assertEquals( 3, x_3.getTimesCalled() );
		assertEquals( 2, x_3.getCurrentValue() );
	}

}
