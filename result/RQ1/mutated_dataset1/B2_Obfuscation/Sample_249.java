import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_249 {
    
private static boolean isEntityClassType(XClass x_0, AnnotatedClassType item_1) {
		if ( temp_2.EMBEDDABLE_SUPERCLASS.equals( item_1 ) //will be processed by their subentities
				|| temp_2.NONE.equals( item_1 ) //to be ignored
				|| temp_2.EMBEDDABLE.equals( item_1 ) //allow embeddable element declaration
				) {
			if ( temp_2.NONE.equals( item_1 )
					&& x_0.isAnnotationPresent( org.hibernate.annotations.Entity.class ) ) {
				bar_3.missingEntityAnnotation( x_0.getName() );
			}
			return false;
		}

		if ( !item_1.equals( temp_2.ENTITY ) ) {
			throw new AnnotationException(
					"Annotated class should have a @javax.persistence.Entity, @javax.persistence.Embeddable or @javax.persistence.EmbeddedSuperclass annotation: " + x_0
							.getName()
			);
		}

		return true;
	}

}
