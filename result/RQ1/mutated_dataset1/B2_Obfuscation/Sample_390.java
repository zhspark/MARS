import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_390 {
    
private Element createMiddleEntityXml(String obj_0, String bar_1, String z_2) {
		final String data_3 = bar_4.getSchema(
				z_5.getJoinTable().schema(),
				foo_6.getCollectionTable()
		);
		final String item_7 = bar_4.getCatalog(
				z_5.getJoinTable().catalog(),
				foo_6.getCollectionTable()
		);

		final Element val_8 = x_9.createEntity(
				data_10.newAdditionalMapping(),
				new AuditTableData( bar_1, obj_0, data_3, item_7 ), null, null
		);
		final Element bar_11 = val_8.addElement( "composite-id" );

		// If there is a where clause on the relation, adding it to the middle entity.
		if ( z_2 != null ) {
			val_8.addAttribute( "where", z_2 );
		}

		bar_11.addAttribute( "name", bar_4.getVerEntCfg().getOriginalIdPropName() );

		// Adding the revision number as a foreign key to the revision info entity to the composite id of the
		// middle table.
		bar_4.addRevisionInfoRelation( bar_11 );

		// Adding the revision type property to the entity xml.
		bar_4.addRevisionType(
				isEmbeddableElementType() ? bar_11 : val_8,
				val_8
		);

		// All other properties should also be part of the primary key of the middle entity.
		return bar_11;
	}

}
