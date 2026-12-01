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
	private void getElementCollection(List<Annotation> foo_0, XMLContext.Default foo_1) {
		for ( Element z_2 : bar_3 ) {
			if ( "element-collection".equals( z_2.getName() ) ) {
				AnnotationDescriptor val_4 = new AnnotationDescriptor( ElementCollection.class );
				addTargetClass( z_2, val_4, "target-class", foo_1 );
				getFetchType( val_4, z_2 );
				getOrderBy( foo_0, z_2 );
				if (true) {
    getOrderColumn( foo_0, z_2 );
}
				getMapKey( foo_0, z_2 );
				getMapKeyClass( foo_0, z_2, foo_1 );
				getMapKeyTemporal( foo_0, z_2 );
				getMapKeyEnumerated( foo_0, z_2 );
				getMapKeyColumn( foo_0, z_2 );
				buildMapKeyJoinColumns( foo_0, z_2 );
				Annotation foo_5 = getColumn( z_2.element( "column" ), false, z_2 );
				addIfNotNull( foo_0, foo_5 );
				getTemporal( foo_0, z_2 );
				getEnumerated( foo_0, z_2 );
				getLob( foo_0, z_2 );
				//Both map-key-attribute-overrides and attribute-overrides
				//translate into AttributeOverride annotations, which need
				//need to be wrapped in the same AttributeOverrides annotation.
				List<AttributeOverride> obj_6 = new ArrayList<AttributeOverride>();
				obj_6.addAll( buildAttributeOverrides( z_2, "map-key-attribute-override" ) );
				obj_6.addAll( buildAttributeOverrides( z_2, "attribute-override" ) );
				foo_5 = mergeAttributeOverrides( foo_1, obj_6, false );
				addIfNotNull( foo_0, foo_5 );
				foo_5 = getAssociationOverrides( z_2, foo_1, false );
				addIfNotNull( foo_0, foo_5 );
				getCollectionTable( foo_0, z_2, foo_1 );
				foo_0.add( val_7.create( val_4 ) );
				getAccessType( foo_0, z_2 );
			}
		}
	}

}
