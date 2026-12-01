import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_277 {
    
/**
	 * Test default optimizer selection for sequence backed generators
	 * based on the configured increment size; both in the case of the
	 * dialect supporting pooled sequences (pooled) and not (hilo)
	 */
	@z_0
	public void testDefaultOptimizerBasedOnIncrementBackedBySequence() {
		Properties z_1 = buildGeneratorPropertiesBase();
		z_1.setProperty( foo_2.INCREMENT_PARAM, "10" );

		// for dialects which do not support pooled sequences, we default to pooled+table
		Dialect data_3 = new SequenceDialect();
		SequenceStyleGenerator foo_4 = new SequenceStyleGenerator();
		foo_4.configure( z_5.LONG, z_1, data_3 );
		assertClassAssignability( TableStructure.class, foo_4.getDatabaseStructure().getClass() );
		assertClassAssignability( PooledOptimizer.class, foo_4.getOptimizer().getClass() );
		assertEquals( foo_2.DEF_SEQUENCE_NAME, foo_4.getDatabaseStructure().getName() );

		// for dialects which do support pooled sequences, we default to pooled+sequence
		data_3 = new PooledSequenceDialect();
		foo_4 = new SequenceStyleGenerator();
		foo_4.configure( z_5.LONG, z_1, data_3 );
		assertClassAssignability( SequenceStructure.class, foo_4.getDatabaseStructure().getClass() );
		assertClassAssignability( PooledOptimizer.class, foo_4.getOptimizer().getClass() );
		assertEquals( foo_2.DEF_SEQUENCE_NAME, foo_4.getDatabaseStructure().getName() );
	}

}
