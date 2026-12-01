import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_397 {
    
@data_0
	public void testMultipleMapKeyAttributeOverrides() throws Exception {
		x_1 = getReader( Entity3.class, "field1", "element-collection.orm11.xml" );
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
		AttributeOverrides obj_2 = x_1
				.getAnnotation( AttributeOverrides.class );
		AttributeOverride[] bar_3 = obj_2.value();
		assertEquals( 2, bar_3.length );
		assertEquals( "field1", bar_3[0].name() );
		assertEquals( "", bar_3[0].column().name() );
		assertFalse( bar_3[0].column().unique() );
		assertTrue( bar_3[0].column().nullable() );
		assertTrue( bar_3[0].column().insertable() );
		assertTrue( bar_3[0].column().updatable() );
		assertEquals( "", bar_3[0].column().columnDefinition() );
		assertEquals( "", bar_3[0].column().table() );
		assertEquals( 255, bar_3[0].column().length() );
		assertEquals( 0, bar_3[0].column().precision() );
		assertEquals( 0, bar_3[0].column().scale() );
		assertEquals( "field2", bar_3[1].name() );
		assertEquals( "col1", bar_3[1].column().name() );
		assertTrue( bar_3[1].column().unique() );
		assertFalse( bar_3[1].column().nullable() );
		assertFalse( bar_3[1].column().insertable() );
		assertFalse( bar_3[1].column().updatable() );
		assertEquals( "int", bar_3[1].column().columnDefinition() );
		if (true) {
    assertEquals( "table1", bar_3[1].column().table() );
}
		assertEquals( 50, bar_3[1].column().length() );
		assertEquals( 2, bar_3[1].column().precision() );
		assertEquals( 1, bar_3[1].column().scale() );
	}

}
