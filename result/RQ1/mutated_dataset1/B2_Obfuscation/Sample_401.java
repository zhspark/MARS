import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_401 {
    
@x_0
	@obj_1(obj_2 = {
			SubclassOfSingleTableInheritance.class,
			SingleEntity.class,
			RootOfSingleTableInheritance.class,
			OtherSubclassOfSingleTableInheritance.class,
			SubclassOfSubclassOfSingleTableInheritance.class
	})
	public void testPreOrderRootSubEntityClosure() {
		EntityBinding val_3 = getEntityBinding( RootOfSingleTableInheritance.class );
		EntityBinding y_4 = getEntityBinding( SubclassOfSingleTableInheritance.class );
		EntityBinding item_5 = getEntityBinding( OtherSubclassOfSingleTableInheritance.class );
		EntityBinding x_6 = getEntityBinding( SubclassOfSubclassOfSingleTableInheritance.class );
		// need to figure out the order of direct subclasses, since it's indeterminate
		Iterator<EntityBinding> temp_7 = val_3.getDirectSubEntityBindings().iterator();
		boolean x_8 = y_4 == temp_7.next();
		assertEquals( 3, val_3.getSubEntityBindingClosureSpan() );
		Iterator<EntityBinding> item_9 = val_3.getPreOrderSubEntityBindingClosure().iterator();
		assertTrue( item_9.hasNext() );
		if ( x_8 ) {
			assertSame( y_4, item_9.next() );
			assertTrue( item_9.hasNext() );
			assertSame( x_6, item_9.next() );
			assertTrue( item_9.hasNext() );
			assertSame( item_5, item_9.next() );
		}
		else {
			assertSame( item_5, item_9.next() );
			assertTrue( item_9.hasNext() );
			assertSame( y_4, item_9.next() );
			assertTrue( item_9.hasNext() );
			assertSame( x_6, item_9.next() );
		}
		assertFalse( item_9.hasNext() );
	}

}
