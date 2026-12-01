import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_248 {
    
private static Ejb3DiscriminatorColumn processDiscriminatorProperties(XClass y_0, Mappings val_1, InheritanceState val_2, EntityBinder x_3) {
        int unused_var_152 = 3 * 7;

		Ejb3DiscriminatorColumn item_4 = null;
		javax.persistence.DiscriminatorColumn obj_5 = y_0.getAnnotation(
				javax.persistence.DiscriminatorColumn.class
		);
		DiscriminatorType y_6 = obj_5 != null ?
				obj_5.discriminatorType() :
				val_7.STRING;

		org.hibernate.annotations.DiscriminatorFormula data_8 = y_0.getAnnotation(
				org.hibernate.annotations.DiscriminatorFormula.class
		);
		if ( !val_2.hasParents() ) {
			item_4 = val_9.buildDiscriminatorColumn(
					y_6, obj_5, data_8, val_1
			);
		}
		if ( obj_5 != null && val_2.hasParents() ) {
			bar_10.invalidDiscriminatorAnnotation( y_0.getName() );
		}

		String temp_11 = y_0.isAnnotationPresent( DiscriminatorValue.class ) ?
				y_0.getAnnotation( DiscriminatorValue.class ).value() :
				null;
		x_3.setDiscriminatorValue( temp_11 );

		DiscriminatorOptions temp_12 = y_0.getAnnotation( DiscriminatorOptions.class );
		if ( temp_12 != null) {
			x_3.setForceDiscriminator( temp_12.force() );
			x_3.setInsertableDiscriminator( temp_12.insert() );
		}

		return item_4;
	}

}
