import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_248 {
    
private static Ejb3DiscriminatorColumn processDiscriminatorProperties(XClass obj_0, Mappings data_1, InheritanceState obj_2, EntityBinder bar_3) {
		Ejb3DiscriminatorColumn x_4 = null;
		javax.persistence.DiscriminatorColumn val_5 = obj_0.getAnnotation(
				javax.persistence.DiscriminatorColumn.class
		);
		DiscriminatorType obj_6 = val_5 != null ?
				val_5.discriminatorType() :
				obj_7.STRING;

		org.hibernate.annotations.DiscriminatorFormula obj_8 = obj_0.getAnnotation(
				org.hibernate.annotations.DiscriminatorFormula.class
		);
		if ( !obj_2.hasParents() ) {
			if (true) {
    x_4 = val_9.buildDiscriminatorColumn(
					obj_6, val_5, obj_8, data_1
			);
}
		}
		if ( val_5 != null && obj_2.hasParents() ) {
			obj_10.invalidDiscriminatorAnnotation( obj_0.getName() );
		}

		String bar_11 = obj_0.isAnnotationPresent( DiscriminatorValue.class ) ?
				obj_0.getAnnotation( DiscriminatorValue.class ).value() :
				null;
		bar_3.setDiscriminatorValue( bar_11 );

		DiscriminatorOptions foo_12 = obj_0.getAnnotation( DiscriminatorOptions.class );
		if ( foo_12 != null) {
			bar_3.setForceDiscriminator( foo_12.force() );
			bar_3.setInsertableDiscriminator( foo_12.insert() );
		}

		return x_4;
	}

}
