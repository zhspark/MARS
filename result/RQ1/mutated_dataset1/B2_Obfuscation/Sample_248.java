import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_248 {
    
private static Ejb3DiscriminatorColumn processDiscriminatorProperties(XClass val_0, Mappings temp_1, InheritanceState item_2, EntityBinder obj_3) {
		Ejb3DiscriminatorColumn val_4 = null;
		javax.persistence.DiscriminatorColumn data_5 = val_0.getAnnotation(
				javax.persistence.DiscriminatorColumn.class
		);
		DiscriminatorType obj_6 = data_5 != null ?
				data_5.discriminatorType() :
				data_7.STRING;

		org.hibernate.annotations.DiscriminatorFormula z_8 = val_0.getAnnotation(
				org.hibernate.annotations.DiscriminatorFormula.class
		);
		if ( !item_2.hasParents() ) {
			val_4 = z_9.buildDiscriminatorColumn(
					obj_6, data_5, z_8, temp_1
			);
		}
		if ( data_5 != null && item_2.hasParents() ) {
			bar_10.invalidDiscriminatorAnnotation( val_0.getName() );
		}

		String val_11 = val_0.isAnnotationPresent( DiscriminatorValue.class ) ?
				val_0.getAnnotation( DiscriminatorValue.class ).value() :
				null;
		obj_3.setDiscriminatorValue( val_11 );

		DiscriminatorOptions y_12 = val_0.getAnnotation( DiscriminatorOptions.class );
		if ( y_12 != null) {
			obj_3.setForceDiscriminator( y_12.force() );
			obj_3.setInsertableDiscriminator( y_12.insert() );
		}

		return val_4;
	}

}
