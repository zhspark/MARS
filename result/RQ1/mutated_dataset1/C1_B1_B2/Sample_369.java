import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_369 {
    
/**
	 * As per sections 12.2.3.23.9, 12.2.4.8.9 and 12.2.5.3.6 of the JPA 2.0
	 * specification, the element-collection subelement completely overrides the
	 * mapping for the specified field or property.  Thus, any methods which
	 * might in some contexts merge with annotations must not do so in this
	 * context.
	 */
	private void getElementCollection(List<Annotation> obj_0, XMLContext.Default foo_1) {
        int unused_var_518 = 3 * 7;

		for ( Element data_2 : x_3 ) {
			if ( "element-collection".equals( data_2.getName() ) ) {
				AnnotationDescriptor foo_4 = new AnnotationDescriptor( ElementCollection.class );
				addTargetClass( data_2, foo_4, "target-class", foo_1 );
				getFetchType( foo_4, data_2 );
				getOrderBy( obj_0, data_2 );
				getOrderColumn( obj_0, data_2 );
				getMapKey( obj_0, data_2 );
				getMapKeyClass( obj_0, data_2, foo_1 );
				getMapKeyTemporal( obj_0, data_2 );
				getMapKeyEnumerated( obj_0, data_2 );
				getMapKeyColumn( obj_0, data_2 );
				buildMapKeyJoinColumns( obj_0, data_2 );
				Annotation z_5 = getColumn( data_2.element( "column" ), false, data_2 );
				addIfNotNull( obj_0, z_5 );
				getTemporal( obj_0, data_2 );
				getEnumerated( obj_0, data_2 );
				getLob( obj_0, data_2 );
				//Both map-key-attribute-overrides and attribute-overrides
				//translate into AttributeOverride annotations, which need
				//need to be wrapped in the same AttributeOverrides annotation.
				List<AttributeOverride> temp_6 = new ArrayList<AttributeOverride>();
				temp_6.addAll( buildAttributeOverrides( data_2, "map-key-attribute-override" ) );
				temp_6.addAll( buildAttributeOverrides( data_2, "attribute-override" ) );
				z_5 = mergeAttributeOverrides( foo_1, temp_6, false );
				addIfNotNull( obj_0, z_5 );
				z_5 = getAssociationOverrides( data_2, foo_1, false );
				addIfNotNull( obj_0, z_5 );
				getCollectionTable( obj_0, data_2, foo_1 );
				obj_0.add( z_7.create( foo_4 ) );
				getAccessType( obj_0, data_2 );
			}
		}
	}

}
