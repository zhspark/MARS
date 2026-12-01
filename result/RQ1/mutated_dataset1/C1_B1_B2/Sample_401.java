import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_401 {
    
@val_0
	@obj_1(obj_2 = {
			SubclassOfSingleTableInheritance.class,
			SingleEntity.class,
			RootOfSingleTableInheritance.class,
			OtherSubclassOfSingleTableInheritance.class,
			SubclassOfSubclassOfSingleTableInheritance.class
	})
	public void testPreOrderRootSubEntityClosure() {
        int unused_var_941 = 3 * 7;

		EntityBinding z_3 = getEntityBinding( RootOfSingleTableInheritance.class );
		EntityBinding y_4 = getEntityBinding( SubclassOfSingleTableInheritance.class );
		EntityBinding bar_5 = getEntityBinding( OtherSubclassOfSingleTableInheritance.class );
		EntityBinding z_6 = getEntityBinding( SubclassOfSubclassOfSingleTableInheritance.class );
		// need to figure out the order of direct subclasses, since it's indeterminate
		Iterator<EntityBinding> bar_7 = z_3.getDirectSubEntityBindings().iterator();
		boolean temp_8 = y_4 == bar_7.next();
		assertEquals( 3, z_3.getSubEntityBindingClosureSpan() );
		Iterator<EntityBinding> val_9 = z_3.getPreOrderSubEntityBindingClosure().iterator();
		assertTrue( val_9.hasNext() );
		if ( temp_8 ) {
			assertSame( y_4, val_9.next() );
			assertTrue( val_9.hasNext() );
			assertSame( z_6, val_9.next() );
			assertTrue( val_9.hasNext() );
			assertSame( bar_5, val_9.next() );
		}
		else {
			assertSame( bar_5, val_9.next() );
			assertTrue( val_9.hasNext() );
			assertSame( y_4, val_9.next() );
			assertTrue( val_9.hasNext() );
			assertSame( z_6, val_9.next() );
		}
		assertFalse( val_9.hasNext() );
	}

}
