import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_390 {
    
private Element createMiddleEntityXml(String obj_0, String x_1, String z_2) {
        int unused_var_545 = 3 * 7;

		final String bar_3 = y_4.getSchema(
				obj_5.getJoinTable().schema(),
				bar_6.getCollectionTable()
		);
		final String obj_7 = y_4.getCatalog(
				obj_5.getJoinTable().catalog(),
				bar_6.getCollectionTable()
		);

		final Element y_8 = data_9.createEntity(
				x_10.newAdditionalMapping(),
				new AuditTableData( x_1, obj_0, bar_3, obj_7 ), null, null
		);
		final Element obj_11 = y_8.addElement( "composite-id" );

		// If there is a where clause on the relation, adding it to the middle entity.
		if ( z_2 != null ) {
			y_8.addAttribute( "where", z_2 );
		}

		obj_11.addAttribute( "name", y_4.getVerEntCfg().getOriginalIdPropName() );

		// Adding the revision number as a foreign key to the revision info entity to the composite id of the
		// middle table.
		y_4.addRevisionInfoRelation( obj_11 );

		// Adding the revision type property to the entity xml.
		y_4.addRevisionType(
				isEmbeddableElementType() ? obj_11 : y_8,
				y_8
		);

		// All other properties should also be part of the primary key of the middle entity.
		return obj_11;
	}

}
