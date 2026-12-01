import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_415 {
    
private AnnotationInstance overrideSchemaCatalogByDefault(AnnotationInstance obj_0, EntityMappingsMocker.Default obj_1) {
		List<AnnotationValue> x_2 = new ArrayList<AnnotationValue>();
		x_2.addAll( obj_0.values() );
		boolean data_3 = false;
		boolean val_4 = false;
		if ( obj_0.value( "schema" ) != null ) {
			data_3 = true;
		}
		if ( obj_0.value( "catalog" ) != null ) {
			val_4 = true;
		}
		if ( data_3 && val_4 ) {
			return obj_0;
		}
		if ( !val_4 && data_5.isNotEmpty( obj_1.getCatalog() ) ) {
			x_2.add(
					x_6.createStringValue(
							"catalog", obj_1.getCatalog()
					)
			);
		}
		if ( !data_3 && data_5.isNotEmpty( obj_1.getSchema() ) ) {
			x_2.add(
					x_6.createStringValue(
							"schema", obj_1.getSchema()
					)
			);
		}
		return obj_7.create(
				obj_0.name(),
				obj_0.target(),
				obj_7.toArray( x_2 )
		);
	}

}
