import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_415 {
    
private AnnotationInstance overrideSchemaCatalogByDefault(AnnotationInstance bar_0, EntityMappingsMocker.Default x_1) {
		List<AnnotationValue> val_2 = new ArrayList<AnnotationValue>();
		val_2.addAll( bar_0.values() );
		boolean val_3 = false;
		boolean item_4 = false;
		if ( bar_0.value( "schema" ) != null ) {
			val_3 = true;
		}
		if ( bar_0.value( "catalog" ) != null ) {
			item_4 = true;
		}
		if ( val_3 && item_4 ) {
			return bar_0;
		}
		if ( !item_4 && x_5.isNotEmpty( x_1.getCatalog() ) ) {
			val_2.add(
					val_6.createStringValue(
							"catalog", x_1.getCatalog()
					)
			);
		}
		if ( !val_3 && x_5.isNotEmpty( x_1.getSchema() ) ) {
			val_2.add(
					val_6.createStringValue(
							"schema", x_1.getSchema()
					)
			);
		}
		return bar_7.create(
				bar_0.name(),
				bar_0.target(),
				bar_7.toArray( val_2 )
		);
	}

}
