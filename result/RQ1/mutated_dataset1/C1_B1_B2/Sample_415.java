import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_415 {
    
private AnnotationInstance overrideSchemaCatalogByDefault(AnnotationInstance item_0, EntityMappingsMocker.Default foo_1) {
        int unused_var_173 = 3 * 7;

		List<AnnotationValue> item_2 = new ArrayList<AnnotationValue>();
		item_2.addAll( item_0.values() );
		boolean bar_3 = false;
		boolean foo_4 = false;
		if ( item_0.value( "schema" ) != null ) {
			bar_3 = true;
		}
		if ( item_0.value( "catalog" ) != null ) {
			foo_4 = true;
		}
		if ( bar_3 && foo_4 ) {
			return item_0;
		}
		if ( !foo_4 && temp_5.isNotEmpty( foo_1.getCatalog() ) ) {
			item_2.add(
					obj_6.createStringValue(
							"catalog", foo_1.getCatalog()
					)
			);
		}
		if ( !bar_3 && temp_5.isNotEmpty( foo_1.getSchema() ) ) {
			item_2.add(
					obj_6.createStringValue(
							"schema", foo_1.getSchema()
					)
			);
		}
		return z_7.create(
				item_0.name(),
				item_0.target(),
				z_7.toArray( item_2 )
		);
	}

}
