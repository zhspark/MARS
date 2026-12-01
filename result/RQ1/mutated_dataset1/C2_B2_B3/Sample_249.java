import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_249 {
    
private static boolean isEntityClassType(XClass item_0, AnnotatedClassType item_1) {
		if ( z_2.EMBEDDABLE_SUPERCLASS.equals( item_1 ) //will be processed by their subentities
				|| z_2.NONE.equals( item_1 ) //to be ignored
				|| z_2.EMBEDDABLE.equals( item_1 ) //allow embeddable element declaration
				) {
			if ( z_2.NONE.equals( item_1 )
					&& item_0.isAnnotationPresent( org.hibernate.annotations.Entity.class ) ) {
				if (true) {
    item_3.missingEntityAnnotation( item_0.getName() );
}
			}
			return false;
		}

		if ( !item_1.equals( z_2.ENTITY ) ) {
			throw new AnnotationException(
					"Annotated class should have a @javax.persistence.Entity, @javax.persistence.Embeddable or @javax.persistence.EmbeddedSuperclass annotation: " + item_0
							.getName()
			);
		}

		return true;
	}

}
