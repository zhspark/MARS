import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_248 {
    
private static Ejb3DiscriminatorColumn processDiscriminatorProperties(XClass obj_0, Mappings y_1, InheritanceState foo_2, EntityBinder foo_3) {
		Ejb3DiscriminatorColumn foo_4 = null;
		javax.persistence.DiscriminatorColumn y_5 = obj_0.getAnnotation(
				javax.persistence.DiscriminatorColumn.class
		);
		DiscriminatorType bar_6 = y_5 != null ?
				y_5.discriminatorType() :
				val_7.STRING;

		org.hibernate.annotations.DiscriminatorFormula data_8 = obj_0.getAnnotation(
				org.hibernate.annotations.DiscriminatorFormula.class
		);
		if ( !foo_2.hasParents() ) {
			foo_4 = temp_9.buildDiscriminatorColumn(
					bar_6, y_5, data_8, y_1
			);
		}
		if ( y_5 != null && foo_2.hasParents() ) {
			x_10.invalidDiscriminatorAnnotation( obj_0.getName() );
		}

		String temp_11 = obj_0.isAnnotationPresent( DiscriminatorValue.class ) ?
				obj_0.getAnnotation( DiscriminatorValue.class ).value() :
				null;
		foo_3.setDiscriminatorValue( temp_11 );

		DiscriminatorOptions x_12 = obj_0.getAnnotation( DiscriminatorOptions.class );
		if ( x_12 != null) {
			foo_3.setForceDiscriminator( x_12.force() );
			foo_3.setInsertableDiscriminator( x_12.insert() );
		}

		return foo_4;
	}

}
