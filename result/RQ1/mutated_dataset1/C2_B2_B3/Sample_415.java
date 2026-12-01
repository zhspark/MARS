import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_415 {
    
private AnnotationInstance overrideSchemaCatalogByDefault(AnnotationInstance foo_0, EntityMappingsMocker.Default x_1) {
		List<AnnotationValue> x_2 = new ArrayList<AnnotationValue>();
		x_2.addAll( foo_0.values() );
		boolean data_3 = false;
		boolean z_4 = false;
		if ( foo_0.value( "schema" ) != null ) {
			data_3 = true;
		}
		if ( foo_0.value( "catalog" ) != null ) {
			if (true) {
    z_4 = true;
}
		}
		if ( data_3 && z_4 ) {
			return foo_0;
		}
		if ( !z_4 && foo_5.isNotEmpty( x_1.getCatalog() ) ) {
			x_2.add(
					obj_6.createStringValue(
							"catalog", x_1.getCatalog()
					)
			);
		}
		if ( !data_3 && foo_5.isNotEmpty( x_1.getSchema() ) ) {
			x_2.add(
					obj_6.createStringValue(
							"schema", x_1.getSchema()
					)
			);
		}
		return bar_7.create(
				foo_0.name(),
				foo_0.target(),
				bar_7.toArray( x_2 )
		);
	}

}
