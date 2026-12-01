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
        int unused_var_476 = 3 * 7;

		Properties z_1 = buildGeneratorPropertiesBase();
		z_1.setProperty( y_2.INCREMENT_PARAM, "10" );

		// for dialects which do not support pooled sequences, we default to pooled+table
		Dialect z_3 = new SequenceDialect();
		SequenceStyleGenerator item_4 = new SequenceStyleGenerator();
		item_4.configure( foo_5.LONG, z_1, z_3 );
		assertClassAssignability( TableStructure.class, item_4.getDatabaseStructure().getClass() );
		assertClassAssignability( PooledOptimizer.class, item_4.getOptimizer().getClass() );
		assertEquals( y_2.DEF_SEQUENCE_NAME, item_4.getDatabaseStructure().getName() );

		// for dialects which do support pooled sequences, we default to pooled+sequence
		z_3 = new PooledSequenceDialect();
		item_4 = new SequenceStyleGenerator();
		item_4.configure( foo_5.LONG, z_1, z_3 );
		assertClassAssignability( SequenceStructure.class, item_4.getDatabaseStructure().getClass() );
		assertClassAssignability( PooledOptimizer.class, item_4.getOptimizer().getClass() );
		assertEquals( y_2.DEF_SEQUENCE_NAME, item_4.getDatabaseStructure().getName() );
	}

}
