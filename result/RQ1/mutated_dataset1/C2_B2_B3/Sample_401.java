import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_401 {
    
@temp_0
	@y_1(obj_2 = {
			SubclassOfSingleTableInheritance.class,
			SingleEntity.class,
			RootOfSingleTableInheritance.class,
			OtherSubclassOfSingleTableInheritance.class,
			SubclassOfSubclassOfSingleTableInheritance.class
	})
	public void testPreOrderRootSubEntityClosure() {
		EntityBinding temp_3 = getEntityBinding( RootOfSingleTableInheritance.class );
		EntityBinding x_4 = getEntityBinding( SubclassOfSingleTableInheritance.class );
		EntityBinding z_5 = getEntityBinding( OtherSubclassOfSingleTableInheritance.class );
		EntityBinding x_6 = getEntityBinding( SubclassOfSubclassOfSingleTableInheritance.class );
		// need to figure out the order of direct subclasses, since it's indeterminate
		Iterator<EntityBinding> foo_7 = temp_3.getDirectSubEntityBindings().iterator();
		boolean foo_8 = x_4 == foo_7.next();
		assertEquals( 3, temp_3.getSubEntityBindingClosureSpan() );
		Iterator<EntityBinding> item_9 = temp_3.getPreOrderSubEntityBindingClosure().iterator();
		assertTrue( item_9.hasNext() );
		if ( foo_8 ) {
			if (true) {
    assertSame( x_4, item_9.next() );
}
			assertTrue( item_9.hasNext() );
			assertSame( x_6, item_9.next() );
			assertTrue( item_9.hasNext() );
			assertSame( z_5, item_9.next() );
		}
		else {
			assertSame( z_5, item_9.next() );
			assertTrue( item_9.hasNext() );
			assertSame( x_4, item_9.next() );
			assertTrue( item_9.hasNext() );
			assertSame( x_6, item_9.next() );
		}
		assertFalse( item_9.hasNext() );
	}

}
