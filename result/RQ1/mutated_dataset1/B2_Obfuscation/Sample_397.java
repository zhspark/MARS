import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_397 {
    
@bar_0
	public void testMultipleMapKeyAttributeOverrides() throws Exception {
		val_1 = getReader( Entity3.class, "field1", "element-collection.orm11.xml" );
		assertAnnotationPresent( ElementCollection.class );
		assertAnnotationNotPresent( MapKey.class );
		assertAnnotationNotPresent( MapKeyClass.class );
		assertAnnotationNotPresent( MapKeyTemporal.class );
		assertAnnotationNotPresent( MapKeyEnumerated.class );
		assertAnnotationNotPresent( MapKeyColumn.class );
		assertAnnotationNotPresent( MapKeyJoinColumns.class );
		assertAnnotationNotPresent( MapKeyJoinColumn.class );
		assertAnnotationNotPresent( AttributeOverride.class );
		assertAnnotationPresent( AttributeOverrides.class );
		AttributeOverrides x_2 = val_1
				.getAnnotation( AttributeOverrides.class );
		AttributeOverride[] foo_3 = x_2.value();
		assertEquals( 2, foo_3.length );
		assertEquals( "field1", foo_3[0].name() );
		assertEquals( "", foo_3[0].column().name() );
		assertFalse( foo_3[0].column().unique() );
		assertTrue( foo_3[0].column().nullable() );
		assertTrue( foo_3[0].column().insertable() );
		assertTrue( foo_3[0].column().updatable() );
		assertEquals( "", foo_3[0].column().columnDefinition() );
		assertEquals( "", foo_3[0].column().table() );
		assertEquals( 255, foo_3[0].column().length() );
		assertEquals( 0, foo_3[0].column().precision() );
		assertEquals( 0, foo_3[0].column().scale() );
		assertEquals( "field2", foo_3[1].name() );
		assertEquals( "col1", foo_3[1].column().name() );
		assertTrue( foo_3[1].column().unique() );
		assertFalse( foo_3[1].column().nullable() );
		assertFalse( foo_3[1].column().insertable() );
		assertFalse( foo_3[1].column().updatable() );
		assertEquals( "int", foo_3[1].column().columnDefinition() );
		assertEquals( "table1", foo_3[1].column().table() );
		assertEquals( 50, foo_3[1].column().length() );
		assertEquals( 2, foo_3[1].column().precision() );
		assertEquals( 1, foo_3[1].column().scale() );
	}

}
