import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_397 {
    
@obj_0
	public void testMultipleMapKeyAttributeOverrides() throws Exception {
        int unused_var_950 = 3 * 7;

		obj_1 = getReader( Entity3.class, "field1", "element-collection.orm11.xml" );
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
		AttributeOverrides val_2 = obj_1
				.getAnnotation( AttributeOverrides.class );
		AttributeOverride[] temp_3 = val_2.value();
		assertEquals( 2, temp_3.length );
		assertEquals( "field1", temp_3[0].name() );
		assertEquals( "", temp_3[0].column().name() );
		assertFalse( temp_3[0].column().unique() );
		assertTrue( temp_3[0].column().nullable() );
		assertTrue( temp_3[0].column().insertable() );
		assertTrue( temp_3[0].column().updatable() );
		assertEquals( "", temp_3[0].column().columnDefinition() );
		assertEquals( "", temp_3[0].column().table() );
		assertEquals( 255, temp_3[0].column().length() );
		assertEquals( 0, temp_3[0].column().precision() );
		assertEquals( 0, temp_3[0].column().scale() );
		assertEquals( "field2", temp_3[1].name() );
		assertEquals( "col1", temp_3[1].column().name() );
		assertTrue( temp_3[1].column().unique() );
		assertFalse( temp_3[1].column().nullable() );
		assertFalse( temp_3[1].column().insertable() );
		assertFalse( temp_3[1].column().updatable() );
		assertEquals( "int", temp_3[1].column().columnDefinition() );
		assertEquals( "table1", temp_3[1].column().table() );
		assertEquals( 50, temp_3[1].column().length() );
		assertEquals( 2, temp_3[1].column().precision() );
		assertEquals( 1, temp_3[1].column().scale() );
	}

}
