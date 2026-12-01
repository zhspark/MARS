import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_249 {
    
private static boolean isEntityClassType(XClass z_0, AnnotatedClassType foo_1) {
		if ( foo_2.EMBEDDABLE_SUPERCLASS.equals( foo_1 ) //will be processed by their subentities
				|| foo_2.NONE.equals( foo_1 ) //to be ignored
				|| foo_2.EMBEDDABLE.equals( foo_1 ) //allow embeddable element declaration
				) {
			if ( foo_2.NONE.equals( foo_1 )
					&& z_0.isAnnotationPresent( org.hibernate.annotations.Entity.class ) ) {
				val_3.missingEntityAnnotation( z_0.getName() );
			}
			return false;
		}

		if ( !foo_1.equals( foo_2.ENTITY ) ) {
			throw new AnnotationException(
					"Annotated class should have a @javax.persistence.Entity, @javax.persistence.Embeddable or @javax.persistence.EmbeddedSuperclass annotation: " + z_0
							.getName()
			);
		}

		return true;
	}

}
