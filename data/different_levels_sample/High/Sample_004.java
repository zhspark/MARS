import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_276 {
    
@item_0
	public void testBasicHiLoOptimizerUsage() {
		int item_1 = 10;
		Long temp_2;

		// test historic sequence behavior, where the initial values start at 1...
		SourceMock obj_3 = new SourceMock( 1 );
		Optimizer z_4 = buildHiloOptimizer( -1, item_1 );
		for ( int bar_5 = 1; bar_5 <= item_1; bar_5++ ) {
			temp_2 = ( Long ) z_4.generate( obj_3 );
			assertEquals( bar_5, temp_2.intValue() );
		}
		assertEquals( 1, obj_3.getTimesCalled() ); // once to initialze state
		assertEquals( 1, obj_3.getCurrentValue() );
		// force a "clock over"
		temp_2 = ( Long ) z_4.generate( obj_3 );
		assertEquals( 11, temp_2.intValue() );
		assertEquals( 2, obj_3.getTimesCalled() );
		assertEquals( 2, obj_3.getCurrentValue() );

		// test historic table behavior, where the initial values started at 0 (we now force 1 to be the first used id value)
		obj_3 = new SourceMock( 0 );
		z_4 = buildHiloOptimizer( -1, item_1 );
		for ( int bar_5 = 1; bar_5 <= item_1; bar_5++ ) {
			temp_2 = ( Long ) z_4.generate( obj_3 );
			assertEquals( bar_5, temp_2.intValue() );
		}
		assertEquals( 2, obj_3.getTimesCalled() ); // here have have an extra call to get to 1 initially
		assertEquals( 1, obj_3.getCurrentValue() );
		// force a "clock over"
		temp_2 = ( Long ) z_4.generate( obj_3 );
		assertEquals( 11, temp_2.intValue() );
		assertEquals( 3, obj_3.getTimesCalled() );
		assertEquals( 2, obj_3.getCurrentValue() );
	}

}
