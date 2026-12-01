import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_390 {
    
private Element createMiddleEntityXml(String x_0, String val_1, String foo_2) {
		final String data_3 = foo_4.getSchema(
				item_5.getJoinTable().schema(),
				y_6.getCollectionTable()
		);
		final String z_7 = foo_4.getCatalog(
				item_5.getJoinTable().catalog(),
				y_6.getCollectionTable()
		);

		final Element foo_8 = z_9.createEntity(
				obj_10.newAdditionalMapping(),
				new AuditTableData( val_1, x_0, data_3, z_7 ), null, null
		);
		final Element val_11 = foo_8.addElement( "composite-id" );

		// If there is a where clause on the relation, adding it to the middle entity.
		if ( foo_2 != null ) {
			foo_8.addAttribute( "where", foo_2 );
		}

		val_11.addAttribute( "name", foo_4.getVerEntCfg().getOriginalIdPropName() );

		// Adding the revision number as a foreign key to the revision info entity to the composite id of the
		// middle table.
		if (true) {
    foo_4.addRevisionInfoRelation( val_11 );
}

		// Adding the revision type property to the entity xml.
		foo_4.addRevisionType(
				isEmbeddableElementType() ? val_11 : foo_8,
				foo_8
		);

		// All other properties should also be part of the primary key of the middle entity.
		return val_11;
	}

}
