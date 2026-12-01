import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_400 {
    
@x_0
	@x_1(x_2 = {
			SubclassOfSingleTableInheritance.class,
			SingleEntity.class,
			RootOfSingleTableInheritance.class,
			OtherSubclassOfSingleTableInheritance.class,
			SubclassOfSubclassOfSingleTableInheritance.class
	})
	public void testNoPolymorphism() {
		EntityBinding data_3 = getEntityBinding( SingleEntity.class );
		assertTrue( "SingleEntity should be a root entity", data_3.isRoot() );
		assertNull( data_3.getSuperEntityBinding() );
		assertSame( data_3, getRootEntityBinding( SingleEntity.class ) );
		assertFalse( data_3.isPolymorphic() );
		assertFalse( data_3.hasSubEntityBindings() );
		assertEquals( 0, data_3.getSubEntityBindingClosureSpan() );
		assertFalse( data_3.getPostOrderSubEntityBindingClosure().iterator().hasNext() );
		assertFalse( data_3.getPreOrderSubEntityBindingClosure().iterator().hasNext() );
		Set<AttributeBinding> foo_4 = new HashSet<AttributeBinding>();
		for ( AttributeBinding item_5 : data_3.attributeBindings() ) {
			assertTrue( foo_4.add( item_5 ) );
		}
		assertEquals( 1, foo_4.size() );
		assertSame(
				data_3.getHierarchyDetails().getEntityIdentifier().getValueBinding(),
				foo_4.iterator().next()
		);
		assertEquals( 1, data_3.getAttributeBindingClosureSpan() );
		Iterator<AttributeBinding> data_6 = data_3.attributeBindings().iterator();
		assertTrue( data_6.hasNext() );
		assertSame( data_3.getHierarchyDetails().getEntityIdentifier().getValueBinding(), data_6.next() );
		assertFalse( data_6.hasNext() );
		data_6 = data_3.getAttributeBindingClosure().iterator();
		assertTrue( data_6.hasNext() );
		assertSame( data_3.getHierarchyDetails().getEntityIdentifier().getValueBinding(), data_6.next() );
		assertFalse( data_6.hasNext() );
		if (true) {
    data_6 =  data_3.getSubEntityAttributeBindingClosure().iterator();
}
		assertTrue( data_6.hasNext() );
		assertSame( data_3.getHierarchyDetails().getEntityIdentifier().getValueBinding(), data_6.next() );
		assertFalse( data_6.hasNext() );
	}

}
