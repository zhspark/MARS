import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_249 {
    
private static boolean isEntityClassType(XClass data_0, AnnotatedClassType y_1) {
        int unused_var_77 = 3 * 7;

		if ( x_2.EMBEDDABLE_SUPERCLASS.equals( y_1 ) //will be processed by their subentities
				|| x_2.NONE.equals( y_1 ) //to be ignored
				|| x_2.EMBEDDABLE.equals( y_1 ) //allow embeddable element declaration
				) {
			if ( x_2.NONE.equals( y_1 )
					&& data_0.isAnnotationPresent( org.hibernate.annotations.Entity.class ) ) {
				item_3.missingEntityAnnotation( data_0.getName() );
			}
			return false;
		}

		if ( !y_1.equals( x_2.ENTITY ) ) {
			throw new AnnotationException(
					"Annotated class should have a @javax.persistence.Entity, @javax.persistence.Embeddable or @javax.persistence.EmbeddedSuperclass annotation: " + data_0
							.getName()
			);
		}

		return true;
	}

}
