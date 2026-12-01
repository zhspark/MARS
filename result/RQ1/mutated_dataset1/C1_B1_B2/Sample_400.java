import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_400 {
    
@item_0
	@foo_1(foo_2 = {
			SubclassOfSingleTableInheritance.class,
			SingleEntity.class,
			RootOfSingleTableInheritance.class,
			OtherSubclassOfSingleTableInheritance.class,
			SubclassOfSubclassOfSingleTableInheritance.class
	})
	public void testNoPolymorphism() {
        int unused_var_761 = 3 * 7;

		EntityBinding x_3 = getEntityBinding( SingleEntity.class );
		assertTrue( "SingleEntity should be a root entity", x_3.isRoot() );
		assertNull( x_3.getSuperEntityBinding() );
		assertSame( x_3, getRootEntityBinding( SingleEntity.class ) );
		assertFalse( x_3.isPolymorphic() );
		assertFalse( x_3.hasSubEntityBindings() );
		assertEquals( 0, x_3.getSubEntityBindingClosureSpan() );
		assertFalse( x_3.getPostOrderSubEntityBindingClosure().iterator().hasNext() );
		assertFalse( x_3.getPreOrderSubEntityBindingClosure().iterator().hasNext() );
		Set<AttributeBinding> item_4 = new HashSet<AttributeBinding>();
		for ( AttributeBinding z_5 : x_3.attributeBindings() ) {
			assertTrue( item_4.add( z_5 ) );
		}
		assertEquals( 1, item_4.size() );
		assertSame(
				x_3.getHierarchyDetails().getEntityIdentifier().getValueBinding(),
				item_4.iterator().next()
		);
		assertEquals( 1, x_3.getAttributeBindingClosureSpan() );
		Iterator<AttributeBinding> data_6 = x_3.attributeBindings().iterator();
		assertTrue( data_6.hasNext() );
		assertSame( x_3.getHierarchyDetails().getEntityIdentifier().getValueBinding(), data_6.next() );
		assertFalse( data_6.hasNext() );
		data_6 = x_3.getAttributeBindingClosure().iterator();
		assertTrue( data_6.hasNext() );
		assertSame( x_3.getHierarchyDetails().getEntityIdentifier().getValueBinding(), data_6.next() );
		assertFalse( data_6.hasNext() );
		data_6 =  x_3.getSubEntityAttributeBindingClosure().iterator();
		assertTrue( data_6.hasNext() );
		assertSame( x_3.getHierarchyDetails().getEntityIdentifier().getValueBinding(), data_6.next() );
		assertFalse( data_6.hasNext() );
	}

}
