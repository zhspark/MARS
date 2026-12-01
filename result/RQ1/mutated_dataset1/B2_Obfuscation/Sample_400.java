import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_400 {
    
@obj_0
	@y_1(obj_2 = {
			SubclassOfSingleTableInheritance.class,
			SingleEntity.class,
			RootOfSingleTableInheritance.class,
			OtherSubclassOfSingleTableInheritance.class,
			SubclassOfSubclassOfSingleTableInheritance.class
	})
	public void testNoPolymorphism() {
		EntityBinding obj_3 = getEntityBinding( SingleEntity.class );
		assertTrue( "SingleEntity should be a root entity", obj_3.isRoot() );
		assertNull( obj_3.getSuperEntityBinding() );
		assertSame( obj_3, getRootEntityBinding( SingleEntity.class ) );
		assertFalse( obj_3.isPolymorphic() );
		assertFalse( obj_3.hasSubEntityBindings() );
		assertEquals( 0, obj_3.getSubEntityBindingClosureSpan() );
		assertFalse( obj_3.getPostOrderSubEntityBindingClosure().iterator().hasNext() );
		assertFalse( obj_3.getPreOrderSubEntityBindingClosure().iterator().hasNext() );
		Set<AttributeBinding> temp_4 = new HashSet<AttributeBinding>();
		for ( AttributeBinding val_5 : obj_3.attributeBindings() ) {
			assertTrue( temp_4.add( val_5 ) );
		}
		assertEquals( 1, temp_4.size() );
		assertSame(
				obj_3.getHierarchyDetails().getEntityIdentifier().getValueBinding(),
				temp_4.iterator().next()
		);
		assertEquals( 1, obj_3.getAttributeBindingClosureSpan() );
		Iterator<AttributeBinding> obj_6 = obj_3.attributeBindings().iterator();
		assertTrue( obj_6.hasNext() );
		assertSame( obj_3.getHierarchyDetails().getEntityIdentifier().getValueBinding(), obj_6.next() );
		assertFalse( obj_6.hasNext() );
		obj_6 = obj_3.getAttributeBindingClosure().iterator();
		assertTrue( obj_6.hasNext() );
		assertSame( obj_3.getHierarchyDetails().getEntityIdentifier().getValueBinding(), obj_6.next() );
		assertFalse( obj_6.hasNext() );
		obj_6 =  obj_3.getSubEntityAttributeBindingClosure().iterator();
		assertTrue( obj_6.hasNext() );
		assertSame( obj_3.getHierarchyDetails().getEntityIdentifier().getValueBinding(), obj_6.next() );
		assertFalse( obj_6.hasNext() );
	}

}
