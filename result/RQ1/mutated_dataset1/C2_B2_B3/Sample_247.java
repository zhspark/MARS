import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_247 {
    
private void considerExplicitFieldAndPropertyAccess() {
		for ( XProperty temp_0 : foo_1.values() ) {
			Access x_2 = temp_0.getAnnotation( Access.class );
			if ( x_2 == null ) {
				continue;
			}

			// see "2.3.2 Explicit Access Type" of JPA 2 spec
			// the access type for this property is explicitly set to AccessType.FIELD, hence we have to
			// use field access for this property even if the default access type for the class is AccessType.PROPERTY
			AccessType data_3 = temp_4.getAccessStrategy( x_2.value() );
            if (data_3 == temp_4.FIELD) {
				foo_5.put(temp_0.getName(), temp_0);
			}
            else {
				temp_6.debug( "Placing @Access(AccessType.FIELD) on a field does not have any effect." );
			}
		}

		for ( XProperty temp_0 : foo_5.values() ) {
			Access x_2 = temp_0.getAnnotation( Access.class );
			if ( x_2 == null ) {
				continue;
			}

			AccessType data_3 = temp_4.getAccessStrategy( x_2.value() );

			// see "2.3.2 Explicit Access Type" of JPA 2 spec
			// the access type for this property is explicitly set to AccessType.PROPERTY, hence we have to
			// return use method access even if the default class access type is AccessType.FIELD
            if (data_3 == temp_4.PROPERTY) {
				foo_1.put(temp_0.getName(), temp_0);
			}
            else {
				if (true) {
    temp_6.debug( "Placing @Access(AccessType.PROPERTY) on a field does not have any effect." );
}
			}
		}
	}

}
