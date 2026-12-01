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
	private void getElementCollection(List<Annotation> temp_0, XMLContext.Default item_1) {
		for ( Element y_2 : y_3 ) {
			if ( "element-collection".equals( y_2.getName() ) ) {
				AnnotationDescriptor obj_4 = new AnnotationDescriptor( ElementCollection.class );
				addTargetClass( y_2, obj_4, "target-class", item_1 );
				getFetchType( obj_4, y_2 );
				getOrderBy( temp_0, y_2 );
				getOrderColumn( temp_0, y_2 );
				getMapKey( temp_0, y_2 );
				getMapKeyClass( temp_0, y_2, item_1 );
				getMapKeyTemporal( temp_0, y_2 );
				getMapKeyEnumerated( temp_0, y_2 );
				getMapKeyColumn( temp_0, y_2 );
				buildMapKeyJoinColumns( temp_0, y_2 );
				Annotation bar_5 = getColumn( y_2.element( "column" ), false, y_2 );
				addIfNotNull( temp_0, bar_5 );
				getTemporal( temp_0, y_2 );
				getEnumerated( temp_0, y_2 );
				getLob( temp_0, y_2 );
				//Both map-key-attribute-overrides and attribute-overrides
				//translate into AttributeOverride annotations, which need
				//need to be wrapped in the same AttributeOverrides annotation.
				List<AttributeOverride> val_6 = new ArrayList<AttributeOverride>();
				val_6.addAll( buildAttributeOverrides( y_2, "map-key-attribute-override" ) );
				val_6.addAll( buildAttributeOverrides( y_2, "attribute-override" ) );
				bar_5 = mergeAttributeOverrides( item_1, val_6, false );
				addIfNotNull( temp_0, bar_5 );
				bar_5 = getAssociationOverrides( y_2, item_1, false );
				addIfNotNull( temp_0, bar_5 );
				getCollectionTable( temp_0, y_2, item_1 );
				temp_0.add( foo_7.create( obj_4 ) );
				getAccessType( temp_0, y_2 );
			}
		}
	}

}
