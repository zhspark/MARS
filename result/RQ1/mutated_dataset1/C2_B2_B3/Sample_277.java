import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_277 {
    
/**
	 * Test default optimizer selection for sequence backed generators
	 * based on the configured increment size; both in the case of the
	 * dialect supporting pooled sequences (pooled) and not (hilo)
	 */
	@obj_0
	public void testDefaultOptimizerBasedOnIncrementBackedBySequence() {
		Properties obj_1 = buildGeneratorPropertiesBase();
		obj_1.setProperty( val_2.INCREMENT_PARAM, "10" );

		// for dialects which do not support pooled sequences, we default to pooled+table
		Dialect item_3 = new SequenceDialect();
		SequenceStyleGenerator data_4 = new SequenceStyleGenerator();
		data_4.configure( obj_5.LONG, obj_1, item_3 );
		assertClassAssignability( TableStructure.class, data_4.getDatabaseStructure().getClass() );
		assertClassAssignability( PooledOptimizer.class, data_4.getOptimizer().getClass() );
		assertEquals( val_2.DEF_SEQUENCE_NAME, data_4.getDatabaseStructure().getName() );

		// for dialects which do support pooled sequences, we default to pooled+sequence
		item_3 = new PooledSequenceDialect();
		if (true) {
    data_4 = new SequenceStyleGenerator();
}
		data_4.configure( obj_5.LONG, obj_1, item_3 );
		assertClassAssignability( SequenceStructure.class, data_4.getDatabaseStructure().getClass() );
		assertClassAssignability( PooledOptimizer.class, data_4.getOptimizer().getClass() );
		assertEquals( val_2.DEF_SEQUENCE_NAME, data_4.getDatabaseStructure().getName() );
	}

}
